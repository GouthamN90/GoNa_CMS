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

function handleLeftSearch(event) {
    if (event.key === 'Enter') {
        // CRITICAL: Prevent Enter key from submitting the outer <form>
        event.preventDefault(); 
        
        const query = event.target.value.trim();
        fetchParentlessNavNodes(query);
    }
}

async function fetchParentlessNavNodes(searchQuery) {
	const contextPath = document.getElementById('contextPath').value;
    const statusEl = document.getElementById('searchStatus');
    const availableSelect = document.getElementById('availableNodes');
    const selectedSelect = document.getElementById('selectedNodes');
	availableSelect.innerHTML = '';

    statusEl.textContent = 'Searching...';
	
	try {
		const url = contextPath + '/get_parentless_navnodes?searchQuery=' + encodeURIComponent(searchQuery);
        const response = await fetch(url, {
            method: 'GET',
            headers: {
                'Accept': 'application/json'
            }
        });

        if (!response.ok) {
            throw new Error('HTTP error ' + response.status);
        }

        // Expected JSON format: [ { "uid": "nav_1", "name": "Header Nav" }, ... ]
        const nodes = await response.json();

        // Collect existing UIDs from BOTH panes to avoid duplicates
        const existingUids = new Set([
            ...Array.from(availableSelect.options).map(opt => opt.value),
            ...Array.from(selectedSelect.options).map(opt => opt.value)
        ]);

        // Optional: Uncomment the next line if you want to clear old unselected results before adding new ones
        //availableSelect.innerHTML = '';

        let addedCount = 0;
        nodes.forEach(node => {
            if (!existingUids.has(node.uid)) {
                const option = document.createElement('option');
                option.value = node.uid;
                option.textContent = `${node.name} (${node.uid})`;
                availableSelect.appendChild(option);
                existingUids.add(node.uid);
                addedCount++;
            }
        });

        statusEl.textContent = `Found ${nodes.length} node(s)`;
	} catch (error) {
        console.error('Error fetching navnodes:', error);
        statusEl.textContent = 'Failed to fetch nodes.';
    }
}

function moveSelected(sourceId, targetId) {
    const source = document.getElementById(sourceId);
    const target = document.getElementById(targetId);
    
    Array.from(source.selectedOptions).forEach(option => {
        option.selected = false;
        target.appendChild(option);
    });
}

// Move all visible options between panes
function moveAll(sourceId, targetId) {
    const source = document.getElementById(sourceId);
    const target = document.getElementById(targetId);
    
    Array.from(source.options).forEach(option => {
        if (option.style.display !== 'none') {
            option.selected = false;
            target.appendChild(option);
        }
    });
}

// Local filter for right pane
function filterList(inputId, selectId) {
    const filter = document.getElementById(inputId).value.toLowerCase();
    const options = document.getElementById(selectId).options;

    for (let i = 0; i < options.length; i++) {
        const text = options[i].text.toLowerCase();
        options[i].style.display = text.includes(filter) ? '' : 'none';
    }
}

// Select all options in right pane before POST submit
function selectAllRightPane() {
    const rightPane = document.getElementById('selectedNodes');
    for (let i = 0; i < rightPane.options.length; i++) {
        rightPane.options[i].selected = true;
    }
}

document.addEventListener("DOMContentLoaded", () => {
	const container = document.getElementById("parent-childnode-container");
	const navbarid = container.dataset.navbarid;
	const navnodeid = container.dataset.navnodeid;
	let draggedItem = null;
	
	container.querySelectorAll(".page-component-card").forEach(attachCardEvents);
	
	function attachCardEvents(card) {
        card.addEventListener("dragstart", (e) => {
            draggedItem = card;
            e.dataTransfer.effectAllowed = "move";
            card.classList.add("dragging");
        });

        card.addEventListener("dragend", () => {
            card.classList.remove("dragging");
            draggedItem = null;
        });

        card.addEventListener("dragover", (e) => {
            e.preventDefault();
            e.dataTransfer.dropEffect = "move";
        });

        card.addEventListener("drop", async (e) => {
            e.preventDefault();
            const targetCard = card;

            if (!draggedItem || draggedItem === targetCard) return;

            const fromIndex = parseInt(draggedItem.dataset.index, 10);
            const toIndex = parseInt(targetCard.dataset.index, 10);

            // 1. Move element in the DOM
            if (fromIndex < toIndex) {
                targetCard.after(draggedItem);
            } else {
                targetCard.before(draggedItem);
            }

            // 2. Re-assign data-index to reflect new positions
            updateIndices();

            // 3. Notify Spring MVC Backend
            try {
                await sendReorderRequest(navbarid, navnodeid, fromIndex, toIndex);
            } catch (err) {
                console.error("Reorder failed, reloading page...", err);
                window.location.reload(); // Revert on failure
            }
        });
    }

    function updateIndices() {
        const cards = container.querySelectorAll(".page-component-card");
        cards.forEach((card, idx) => {
            card.dataset.index = idx;
        });
    }

    async function sendReorderRequest(navbarid, navnodeid, from, to) {
        const url = `/reorder_childnodes?parentNavBarUid=${navbarid}&parentNodeUid=${navnodeid}&from=${from}&to=${to}`;
        const response = await fetch(url, {
            method: "PATCH",
            headers: {
                "Content-Type": "application/json",
                // Include CSRF token if Spring Security is active:
                // "X-CSRF-TOKEN": document.querySelector('meta[name="_csrf"]')?.content
            }
        });

        if (!response.ok) {
            throw new Error(`Server returned ${response.status}`);
        }
    }
})