function openNavbarModal() {
	const modal = document.getElementById('createNavBarModal');
	document.getElementById("modalNewNavUid").value = ''; 
	document.getElementById("modalNewNavName").value = ''; 
    modal.classList.add('open');
}

function closeNavbarModal() {
    const modal = document.getElementById('createNavBarModal');
    if (modal) {
        modal.classList.remove('open');
    }
}

// Close modal if user clicks outside of the modal window frame content
window.addEventListener('click', function(event) {
    const modal = document.getElementById('createNavBarModal');
    if (event.target === modal) {
        closeNavbarModal();
    }
});