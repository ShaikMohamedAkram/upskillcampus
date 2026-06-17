// Payment and Order placement logic
document.addEventListener('DOMContentLoaded', () => {
    const cart = JSON.parse(localStorage.getItem('foodie_cart')) || [];
    const totalAmountEl = document.getElementById('totalAmount');
    const restaurantIdEl = document.getElementById('restaurantId');
    const cartItemsEl = document.getElementById('cartItems');

    if (cart.length === 0) {
        alertify.error('Your cart is empty! Please add items before payment.');
        window.location.href = 'listRestaurants';
        return;
    }

    let total = 0;
    cart.forEach(item => total += item.price * item.quantity);
    
    totalAmountEl.value = total.toFixed(2);
    restaurantIdEl.value = cart[0].restaurantId;
    cartItemsEl.value = JSON.stringify(cart);
});
