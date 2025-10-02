// ------------------- Items handler on Index ------------------//

let cart = {};
if (localStorage.getItem('cart')) {
  cart = JSON.parse(localStorage.getItem('cart'));
  
  Object.keys(cart).forEach(id => {
    const qtyInput = document.getElementById('qty_' + id);
    if (qtyInput) qtyInput.value = cart[id].quantity;
  });
  updateCartCount();
  syncCartWithSession();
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


document.querySelectorAll('.plus-btn').forEach(button => {
  button.addEventListener('click', () => { 
	const id = button.dataset.id;
	    const name = button.dataset.name;
	    const price = button.dataset.price;
	    const image = button.dataset.image;

	    let qtyInput = document.getElementById('qty_' + id);
	    let qty = parseInt(qtyInput.value) || 0;
	    qty ++;
	    qtyInput.value = qty;

	    cart[id] = { id, name, image, price, quantity: qty };
	    localStorage.setItem('cart', JSON.stringify(cart));
		
		updateCartCount();
		syncCartWithSession();	    
  });
});


document.querySelectorAll('.minus-btn').forEach(button => {
  button.addEventListener('click', () => { 
	const id = button.dataset.id;
	    let qtyInput = document.getElementById('qty_' + id);
	    let qty = parseInt(qtyInput.value) || 0;
	    if (qty > 0){
			qty--;
	    qtyInput.value = qty;

	    if (qty === 0) {
	      delete cart[id];
	    } else {
	      const name = button.dataset.name;
	      const price = button.dataset.price;
	      const image = button.dataset.image;
	      cart[id] = { id, name,image, price, quantity: qty };
	    }
		}
	    localStorage.setItem('cart', JSON.stringify(cart));
		
		updateCartCount();
		syncCartWithSession();
  });
});

function updateCartCount() {
  let cart = JSON.parse(localStorage.getItem('cart')) || {};
  let uniqueItemCount = Object.keys(cart).length;

  const cartCountElement = document.getElementById('cart-count');
  if (cartCountElement) {
    cartCountElement.textContent = uniqueItemCount;
  }
}

document.querySelectorAll('.remove-btn').forEach(button => {
  button.addEventListener('click', () => { 
	const id = button.dataset.id;
		    if (cart[id]) {
		      delete cart[id];
		      localStorage.setItem('cart', JSON.stringify(cart));
		    }
    submitCart();
	syncCartWithSession();    
  });
});

function submitCart() {

const cartItem = JSON.parse(localStorage.getItem('cart'));
const items = Object.values(cartItem);
const form = document.createElement('form');
form.method = 'POST';
form.action = 'cart.jsp';

items.forEach((item, index) => {
  for (let key in item) {
    const input = document.createElement('input');
    input.type = 'hidden';
    input.name = `${key}_${index}`;
    input.value = item[key];
    form.appendChild(input);
  }
  document.body.appendChild(form);
  form.submit();
});

const countInput = document.createElement('input');
countInput.type = 'hidden';
countInput.name = 'itemCount';
countInput.value = items.length;
form.appendChild(countInput);

document.body.appendChild(form);
updateCartCount();
syncCartWithSession();
form.submit();

}
