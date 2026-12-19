package com.gona.app.controller.backoffice;

import java.util.List;

import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.gona.app.constant.GoNaConstants;
import com.gona.app.data.NavigationBarData;
import com.gona.app.data.NavigationNodesData;
import com.gona.app.data.PageableNavbarData;
import com.gona.app.data.PageableNavnodeData;
import com.gona.app.data.SortBy;
import com.gona.app.data.SortOrder;
import com.gona.app.facade.CMSNavigationMenuFacade;
import com.gona.app.form.ChildNodeAssignmentForm;
import com.gona.app.form.NavigationBarForm;
import com.gona.app.form.NavigationNodeForm;
import com.gona.app.model.ApprovalStatus;

import jakarta.validation.Valid;

@Controller
public class CMSNavigationMenuController {
	
	@Autowired
	private CMSNavigationMenuFacade cmsNavigationMenuFacade;
	
	@GetMapping("/navbar_list")
	public String viewNavbarList(Model model, @RequestParam(defaultValue = "0") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "DSC") String sortDir, 
            @RequestParam(defaultValue = "") String searchQuery) {
		final PageableNavbarData pageableNavbarData = cmsNavigationMenuFacade.getNavbarListingData(
				pageNum, pageSize, sortBy, sortDir, searchQuery);
		model.addAttribute("listNavbars", pageableNavbarData.getNavbarList());
		model.addAttribute("pagination", pageableNavbarData.getPageableData());
		model.addAttribute("sortBy", List.of(SortBy.name, SortBy.uid));
		model.addAttribute("sortOrder", SortOrder.values());
		model.addAttribute("searchQuery", searchQuery);
        return GoNaConstants.CMSNAVBAR_LISTING_PAGE;
	}
	
	@GetMapping("/navnode_list")
	public String viewNavNodeList(Model model, @RequestParam(defaultValue = "0") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "DSC") String sortDir, 
            @RequestParam(defaultValue = "") String searchQuery,
            @RequestParam(defaultValue = "") String status) {
		final PageableNavnodeData pageableNavnodeData = cmsNavigationMenuFacade.getNavnodeListingData(
				pageNum, pageSize, sortBy, sortDir, searchQuery, status);
		model.addAttribute("listNavnodes", pageableNavnodeData.getNavnodesList());
		model.addAttribute("pagination", pageableNavnodeData.getPageableData());
		model.addAttribute("sortBy", List.of(SortBy.name, SortBy.uid));
		model.addAttribute("sortOrder", SortOrder.values());
		model.addAttribute("approvalStatus", ApprovalStatus.values());
		model.addAttribute("statusFilter", StringUtils.isNotBlank(status) ? Enum.valueOf(ApprovalStatus.class, status) : null);
		model.addAttribute("searchQuery", searchQuery);
        return GoNaConstants.CMSNAVNODE_LISTING_PAGE;
	}
	
	@PostMapping("/navbar/save")
	public String saveNavigationBar(@Valid @ModelAttribute("navigationBarForm") NavigationBarForm navigationBarForm, 
	                              BindingResult result, 
	                              RedirectAttributes redirectAttributes) {
	    if (result.hasErrors()) {
	    	redirectAttributes.addFlashAttribute("errorMessage", "Validation errors occurred");
	        return "redirect:/navbar_list";
	    }
	    
	    try {
	        String uid = cmsNavigationMenuFacade.saveNavbar(navigationBarForm);
	        redirectAttributes.addFlashAttribute("successMessage", "Saved details successfully ");
	        return "redirect:/navbar_detail/" + uid;
	    } catch (Exception e) {
	    	redirectAttributes.addFlashAttribute("errorMessage", "Error saving Navigation bars: " + e.getMessage());
	    	return "redirect:/navbar_list";
	    }
	    
	}
	
	@PostMapping("/navnode/save")
	public String saveNavigationNode(@Valid @ModelAttribute("navigationNodeForm") NavigationNodeForm navigationNodeForm, 
	                              BindingResult result, 
	                              RedirectAttributes redirectAttributes) {
	    if (result.hasErrors()) {
	    	redirectAttributes.addFlashAttribute("errorMessage", "Validation errors occurred");
	        return "redirect:/navnode_list";
	    }
	    
	    try {
	        String uid = cmsNavigationMenuFacade.saveNavNode(navigationNodeForm);
	        redirectAttributes.addFlashAttribute("successMessage", "Saved details successfully ");
	        return "redirect:/navnode_detail/" + uid;
	    } catch (Exception e) {
	    	redirectAttributes.addFlashAttribute("errorMessage", "Error saving Navigation node: " + e.getMessage());
	    	return "redirect:/navnode_list";
	    }
	    
	}
	
	@GetMapping("/navbar_detail/{uid}")
	public String viewNavbarDetail(Model model, @PathVariable("uid") String uid) {
		try {
			final NavigationBarData navbarData = cmsNavigationMenuFacade.getNavBar(uid);
			model.addAttribute("navbarData", navbarData);
			return GoNaConstants.CMSNAVBAR_DETAIL_PAGE;
		} catch (Exception e) {
			model.addAttribute("errorMessage", "Error fetching Navigation Bar: " + e.getMessage());
			return GoNaConstants.ERROR_404_PAGE;
		}
	}
	
	@GetMapping("/navnode_detail/{uid}")
	public String viewNavnodeDetail(Model model, @PathVariable("uid") String uid) {
		try {
			final NavigationNodesData navnodeData = cmsNavigationMenuFacade.getNavnode(uid);
			model.addAttribute("navnodeData", navnodeData);
			model.addAttribute("approvalStatus", ApprovalStatus.values());
			return GoNaConstants.CMSNAVNODE_DETAIL_PAGE;
		} catch (Exception e) {
			model.addAttribute("errorMessage", "Error fetching Navigation node: " + e.getMessage());
			return GoNaConstants.ERROR_404_PAGE;
		}
	}
	
	@GetMapping("/delete_navbar/{uid}")
	public String deleteNavbar(@PathVariable("uid") String uid, RedirectAttributes redirectAttributes) {
		try {
			cmsNavigationMenuFacade.deleteNavbar(uid);
			redirectAttributes.addFlashAttribute("successMessage", "Deleted Navigation Bar successfully");
		} catch (Exception e) {
			redirectAttributes.addFlashAttribute("errorMessage", "Error deleting Navigation Bar: " + e.getMessage());
		}
		return "redirect:/navbar_list";
	}
	
	@GetMapping("/delete_navnode/{uid}")
	public String deleteNavnode(@PathVariable("uid") String uid, RedirectAttributes redirectAttributes) {
		try {
			cmsNavigationMenuFacade.deleteNavnode(uid);
			redirectAttributes.addFlashAttribute("successMessage", "Deleted Navigation Node successfully");
		} catch (Exception e) {
			redirectAttributes.addFlashAttribute("errorMessage", "Error deleting Navigation Node: " + e.getMessage());
		}
		return "redirect:/navnode_list";
	}
	
	@PostMapping("/assign_childnodes")
	public String assignChildNodes(@ModelAttribute ChildNodeAssignmentForm childNodeAssignmentForm, RedirectAttributes redirectAttributes) {
	    try {
	    	if (isValidChildNodeAssignmentForm(childNodeAssignmentForm, redirectAttributes)) {
	    		cmsNavigationMenuFacade.assignChildNodes(childNodeAssignmentForm);
		        redirectAttributes.addFlashAttribute("successMessage", "Assigned child nodes successfully");
	    	}
	    } catch (Exception e) {
	    	redirectAttributes.addFlashAttribute("errorMessage", "Error assigning child nodes: " + e.getMessage());
	    }
	    
	    return redirectTo(childNodeAssignmentForm.getParentNodeUid(), childNodeAssignmentForm.getParentNavBarUid());
	}

	private boolean isValidChildNodeAssignmentForm(ChildNodeAssignmentForm childNodeAssignmentForm,
			RedirectAttributes redirectAttributes) {
		if (StringUtils.isBlank(childNodeAssignmentForm.getParentNodeUid()) && StringUtils.isBlank(childNodeAssignmentForm.getParentNavBarUid())) {
			redirectAttributes.addFlashAttribute("errorMessage", "Either parent node UID or parent navbar UID must be provided.");
			return false;
		} 
		
		if (CollectionUtils.isEmpty(childNodeAssignmentForm.getChildNodeUids())) {
			redirectAttributes.addFlashAttribute("errorMessage", "At least one child node UID must be provided.");
			return false;
		}
		return true;
	}
	
	private String redirectTo(String parentNodeUid, String parentNavBarUid) {
		if (StringUtils.isNotBlank(parentNodeUid)) {
        	return "redirect:/navnode_detail/" + parentNodeUid;
        } else if (StringUtils.isNotBlank(parentNavBarUid)) {
        	return "redirect:/navbar_detail/" + parentNavBarUid;
        } else {
        	return "redirect:/navnode_list";
        }
	}
	
	@GetMapping("/unassign_childnode")
	public String unassignNavbarChildNode(@RequestParam(value = "parentNavBarUid", required = false) String parentNavBarUid, 
			@RequestParam(value = "parentNodeUid", required = false) String parentNodeUid,
			@RequestParam("childUid") String childUid, RedirectAttributes redirectAttributes) {
		try {
			if (isValidUnassignRequest(parentNavBarUid, parentNodeUid, childUid, redirectAttributes)) {
				cmsNavigationMenuFacade.unassignChildNode(parentNavBarUid, parentNodeUid, childUid);
				redirectAttributes.addFlashAttribute("successMessage", "Unassigned child node successfully");
			}
		} catch (Exception e) {
			redirectAttributes.addFlashAttribute("errorMessage", "Error unassigning child node: " + e.getMessage());
		}
		
		return redirectTo(parentNodeUid, parentNavBarUid);
	}
	
	private boolean isValidUnassignRequest(String parentNavBarUid, String parentNodeUid, String childUid, RedirectAttributes redirectAttributes) {
		if (StringUtils.isBlank(parentNavBarUid) && StringUtils.isBlank(parentNodeUid)) {
			redirectAttributes.addFlashAttribute("errorMessage", "Either parent node UID or parent navbar UID must be provided.");
			return false;
		}
		if (StringUtils.isBlank(childUid)) {
			redirectAttributes.addFlashAttribute("errorMessage", "Child node UID must be provided.");
			return false;
		}
		return true;
	}
	
	@GetMapping("/get_parentless_navnodes")
	@ResponseBody
	public List<NavigationNodesData> getParentlessNavnodes(@RequestParam(value = "searchQuery", required = false) String searchQuery) {
		return cmsNavigationMenuFacade.getParentlessNavnodes(searchQuery);
	}
	
	@PatchMapping("/reorder_childnodes")
	public ResponseEntity<Void> reorderChildNodes(
			@RequestParam(value = "parentNavBarUid", required = false) String parentNavBarUid,
			@RequestParam(value = "parentNodeUid", required = false) String parentNodeUid,
			@RequestParam("from") int from,
			@RequestParam("to") int to) {
		try {
			if (StringUtils.isBlank(parentNavBarUid) && StringUtils.isBlank(parentNodeUid)) {
				return ResponseEntity.badRequest().build();
			}
			
			cmsNavigationMenuFacade.reorderChildNodes(parentNavBarUid, parentNodeUid, (from-1), (to-1)); // Adjusting for 0-based index
			return ResponseEntity.ok().build();
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}

}
