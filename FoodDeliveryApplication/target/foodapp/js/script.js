// Cart logic using localStorage
const CART_KEY = 'foodie_cart';

function getCart() {
    return JSON.parse(localStorage.getItem(CART_KEY)) || [];
}

function addToCart(item) {
    let cart = getCart();
    const existing = cart.find(i => i.id === item.id);
    if (existing) {
        existing.quantity += 1;
    } else {
        cart.push({ ...item, quantity: 1 });
    }
    localStorage.setItem(CART_KEY, JSON.stringify(cart));
    alertify.success('Added ' + item.name + ' to cart!');
}

function renderCart() {
    const cart = getCart();
    const container = document.getElementById('cartItems');
    const totalEl = document.getElementById('cartTotal');
    
    if (!container) return;
    
    container.innerHTML = '';
    let total = 0;

    if (cart.length === 0) {
        container.innerHTML = '<p>Your cart is empty!</p>';
    } else {
        cart.forEach((item, index) => {
            const itemTotal = item.price * item.quantity;
            total += itemTotal;
            container.innerHTML += `
                <div class="card">
                    <h3>${item.name}</h3>
                    <p>${item.description}</p>
                    <p><strong>$${item.price} x ${item.quantity} = $${itemTotal.toFixed(2)}</strong></p>
                    <button onclick="removeFromCart(${index})" style="background: #ccc; color: #333;">Remove</button>
                </div>
            `;
        });
    }
    totalEl.innerText = `Total: $${total.toFixed(2)}`;
}

function removeFromCart(index) {
    let cart = getCart();
    cart.splice(index, 1);
    localStorage.setItem(CART_KEY, JSON.stringify(cart));
    renderCart();
}

// Initialize for cart page
if (document.getElementById('cartItems')) {
    renderCart();
}
