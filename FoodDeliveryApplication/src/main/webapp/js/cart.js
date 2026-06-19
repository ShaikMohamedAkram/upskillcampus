// Updated Cart and Notification Logic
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
    
    // Professional Alertify Notification
    alertify.success(`Added ${item.name} to cart successfully! 🍔`);
}

function renderCart() {
    const cart = getCart();
    const container = document.getElementById('cartItems');
    const totalEl = document.getElementById('cartTotal');
    
    if (!container) return;
    
    container.innerHTML = '';
    let total = 0;

    if (cart.length === 0) {
        container.innerHTML = '<p>Your cart is empty! Time to find some tasty food.</p>';
    } else {
        cart.forEach((item, index) => {
            const itemTotal = item.price * item.quantity;
            total += itemTotal;
            container.innerHTML += `
                <div class="card">
                    <div style="display:flex; justify-content:space-between; align-items:center;">
                        <h3>${item.name}</h3>
                        <button onclick="removeFromCart(${index})" style="background: #ff4757; color: white; padding: 5px 10px; font-size: 12px;">Remove</button>
                    </div>
                    <p>${item.description}</p>
                    <p class="price">$${item.price} x ${item.quantity} = $${itemTotal.toFixed(2)}</p>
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
    alertify.warning('Item removed from cart.');
    renderCart();
}

// Initialize for cart page
if (document.getElementById('cartItems')) {
    renderCart();
}
