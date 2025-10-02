

 // -------------------- Header Menu Toggle --------------------//

 document.addEventListener("DOMContentLoaded", () => {
 // Header handler 
  const navbar = document.querySelector(".navbar");
  const menuBtn = document.querySelector(".menu-btn");
  const menuPanel = document.querySelector(".menu");

  menuBtn.addEventListener("click", () => {
    menuPanel.classList.toggle("open");
    navbar.classList.toggle("active");
  });

  menuPanel.addEventListener("mouseleave", ()=>{
      menuPanel.classList.toggle("open");
      navbar.classList.toggle("active");
  });
 });
 
 // -------------------- Logout Popup --------------------//

 const logoutBtn = document.getElementById("logoutBtn");
 const popup = document.getElementById("popup");

 if (logoutBtn) {
     // Use addEventListener for consistency
     logoutBtn.addEventListener("click", () => {
         popup.style.display = "flex";
     });
 }

 function cancelLogout() {
     // Global function to hide the popup
     if (popup) {
         popup.style.display = "none";
     }
 }

 function confirmLogout() {
     fetch('LogoutServlet', {
         method: 'POST',
         credentials: 'include' 
     }).then(res => {
         if (res.ok) {
             window.location.href = 'index.jsp';
         } else {
             console.error("Logout failed with status:", res.status);
             alert("Logout failed. Please try again.");
         }
     }).catch(err => {
         console.error("Logout failed:", err);
         alert("A network error occurred during logout.");
     });
 }

