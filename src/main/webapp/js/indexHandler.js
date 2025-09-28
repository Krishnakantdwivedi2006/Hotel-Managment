// Show popup

const logoutBtn = document.getElementById("logoutBtn");
const popup = document.getElementById("popup");

logoutBtn.onclick = () => {
    popup.style.display = "flex";
};

function cancelLogout(){
	popup.style.display = "none";
}

function confirmLogout(){
	fetch('LogoutServlet', {
	        method: 'POST',
	        credentials: 'include'
	    }).then(() => {
	        window.location.href = 'index.jsp';
	    }).catch(err => {
	        console.error("Logout failed", err);
	    });
}


// Header handler 
 const navbar = document.querySelector(".navbar");
 const menuBtn = document.querySelector(".menu-btn");
 const menuPanel = document.querySelector(".menu");

 menuBtn.addEventListener("mouseenter",()=>{
   menuPanel.classList.add("open");
   navbar.classList.add("active");
 });

 menuBtn.addEventListener("click", () => {
   menuPanel.classList.toggle("open");
   navbar.classList.toggle("active");
 });

 menuPanel.addEventListener("mouseleave", ()=>{
     menuPanel.classList.toggle("open");
     navbar.classList.toggle("active");
 });

 // Items handeler

 let cart = {};
 if (localStorage.getItem('cart')) {
   cart = JSON.parse(localStorage.getItem('cart'));
   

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

   
   Object.keys(cart).forEach(id => {
     const qtyInput = document.getElementById('qty_' + id);
     if (qtyInput) qtyInput.value = cart[id].quantity;
   });
   updateCartCount();
   syncCartWithSession();

 }

document.querySelectorAll('.plus-btn').forEach(button => {
  button.addEventListener('click', () => { 
    const id = button.dataset.id;
    const name = button.dataset.name;
    const price = button.dataset.price;
    const image = button.dataset.image;

    let qtyInput = document.getElementById('qty_' + id);
    let qty = parseInt(qtyInput.value) || 0;
    qty++;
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

     if (qty > 0) {
       qty--;
       qtyInput.value = qty;

       if (qty === 0) {
         delete cart[id];
       } else {
         const name = button.dataset.name;
         const price = button.dataset.price;
         const image = button.dataset.image;
         cart[id] = { id, name, image, price, quantity: qty };
       }

       localStorage.setItem('cart', JSON.stringify(cart));
	   updateCartCount();
	   syncCartWithSession();
   
     }
   });
 });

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


 function updateCartCount() {
   let cart = JSON.parse(localStorage.getItem('cart')) || {};
   let uniqueItemCount = Object.keys(cart).length;

   const cartCountElement = document.getElementById('cart-count');
   if (cartCountElement) {
     cartCountElement.textContent = uniqueItemCount;
   }
 }

 

 function submitCart() {

 const cartItem = JSON.parse(localStorage.getItem('cart'));
 const items = Object.values(cartItem);
 const form = document.createElement('form');
 form.method = 'POST';
 form.action = 'CartServlet';


 items.forEach((item, index) => {
   for (let key in item) {
     const input = document.createElement('input');
     input.type = 'hidden';
     input.name = `${key}_${index}`;
     input.value = item[key];
     form.appendChild(input);
   }
 });

 const countInput = document.createElement('input');
 countInput.type = 'hidden';
 countInput.name = 'itemCount';
 countInput.value = items.length;
 form.appendChild(countInput);

 document.body.appendChild(form);
 updateCartCount();
 form.submit();

 }
 