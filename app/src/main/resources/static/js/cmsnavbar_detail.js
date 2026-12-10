function deleteNavBarModal() {
	const modal = document.getElementById('removeNavBarModal');
    if (modal) {
        modal.classList.add('open');
    }
}

function closeDeleteNavBarModal() {
    const modal = document.getElementById('removeNavBarModal');
    if (modal) {
        modal.classList.remove('open');
    }
}

function editNavBarModal() {
	const modal = document.getElementById('editNavBarModal');
    modal.classList.add('open');
}

function closeNavbarModal() {
    const modal = document.getElementById('editNavBarModal');
    if (modal) {
        modal.classList.remove('open');
    }
}

// Close modal if user clicks outside of the modal window frame content
window.addEventListener('click', function(event) {
    const modal = document.getElementById('editNavBarModal');
    if (event.target === modal) {
        closeNavbarModal();
    }
});