function deleteNavnodeModal() {
	const modal = document.getElementById('removeNavnodeModal');
    if (modal) {
        modal.classList.add('open');
    }
}

function closeDeleteNavnodeModal() {
    const modal = document.getElementById('removeNavnodeModal');
    if (modal) {
        modal.classList.remove('open');
    }
}

function editNavnodeModal() {
	const modal = document.getElementById('editNavnodeModal');
    modal.classList.add('open');
}

function closeNavnodeModal() {
    const modal = document.getElementById('editNavnodeModal');
    if (modal) {
        modal.classList.remove('open');
    }
}

// Close modal if user clicks outside of the modal window frame content
window.addEventListener('click', function(event) {
    const modal = document.getElementById('editNavnodeModal');
    if (event.target === modal) {
        closeNavnodeModal();
    }
});