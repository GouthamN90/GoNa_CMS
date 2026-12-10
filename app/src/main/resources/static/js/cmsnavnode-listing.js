function openNavnodeModal() {
	const modal = document.getElementById('createNavNodeModal');
	document.getElementById("modalNewNavUid").value = ''; 
	document.getElementById("modalNewNavName").value = '';
	document.getElementById("approvalStatus").value = '';
	document.getElementById("modalCtaLink").value = '';
	document.getElementById("modalThumbImg").value = '';
    modal.classList.add('open');
}

function closeNavnodeModal() {
    const modal = document.getElementById('createNavNodeModal');
    if (modal) {
        modal.classList.remove('open');
    }
}

// Close modal if user clicks outside of the modal window frame content
window.addEventListener('click', function(event) {
    const modal = document.getElementById('createNavNodeModal');
    if (event.target === modal) {
        closeNavnodeModal();
    }
});