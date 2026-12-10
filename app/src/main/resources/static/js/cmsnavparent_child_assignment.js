function openAssignChildNodeModal() {
	const modal = document.getElementById('assignChildNodeModal');
	
    modal.classList.add('open');
}

function closeAssignNodeModal() {
    const modal = document.getElementById('assignChildNodeModal');
    if (modal) {
        modal.classList.remove('open');
    }
}

// Close modal if user clicks outside of the modal window frame content
window.addEventListener('click', function(event) {
    const modal = document.getElementById('assignChildNodeModal');
    if (event.target === modal) {
        closeAssignNodeModal();
    }
});