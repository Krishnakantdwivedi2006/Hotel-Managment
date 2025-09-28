
let cart = {};
function updateCartCount() {
  let cart = JSON.parse(localStorage.getItem('cart')) || {};
  let uniqueItemCount = Object.keys(cart).length;

  const cartCountElement = document.getElementById('cart-count');
  if (cartCountElement) {
    cartCountElement.textContent = uniqueItemCount;
  }
}

function syncCartWithSession() {
  let cart = JSON.parse(localStorage.getItem('cart')) || {};

  fetch('CartSyncServlet', {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json'
    },
    body: JSON.stringify(cart)
  }).then(res => res.json())
    .then(data => {
      console.log("Cart synced with session:", data.status);
    })
    .catch(err => console.error("Error syncing cart:", err));
}


if (localStorage.getItem('cart')) {
  cart = JSON.parse(localStorage.getItem('cart'));
   Object.keys(cart).forEach(id => {
      const qtyInput = document.getElementById('qty_' + id);
      if (qtyInput) qtyInput.value = cart[id].quantity;
    });
    updateCartCount();
  }

document.querySelectorAll('.remove-btn').forEach(button => {
   button.addEventListener('click', () => { 
 	const id = button.dataset.id;
 		    if (cart[id]) {
 		      delete cart[id];
 		      localStorage.setItem('cart', JSON.stringify(cart));
 		    }
			   
   });
 });
 
 function recalcTotals() {
   let cart = JSON.parse(localStorage.getItem('cart')) || {};
   let subTotal = 0;

   Object.values(cart).forEach(item => {
     subTotal += parseFloat(item.price) * item.quantity;
   });

   let cgst = (subTotal * 2.5) / 100;
   let sgst = cgst;
   let s_Tax = cgst + sgst;
   let grandTotal = subTotal + s_Tax;

   // Update DOM
   document.getElementById("subTotal").textContent = subTotal.toFixed(2);
   document.getElementById("cgst").textContent = cgst.toFixed(2);
   document.getElementById("sgst").textContent = sgst.toFixed(2);
   document.getElementById("s_Tax").textContent = s_Tax.toFixed(2);
   document.getElementById("grandTotal").textContent = grandTotal.toFixed(2);
 }

 
 document.querySelectorAll('.remove-btn').forEach(button => {
    button.addEventListener('click', (e) => { 
     e.preventDefault(); // ⛔ stop default form submission / page reload

	const id = button.dataset.id;
		    if (cart[id]) {
		      delete cart[id];
		      localStorage.setItem('cart', JSON.stringify(cart));
			  syncCartWithSession(); 
		    }

     // Optionally remove the row from DOM instantly
     const row = button.closest('.cart-row');
     if (row) row.remove();

     updateCartCount();
     syncCartWithSession();
	 recalcTotals(); 
   });
 });
