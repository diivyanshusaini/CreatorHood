package com.example

import com.example.model.CollabPipelineTab
import com.example.model.ExploreSegment
import com.example.model.UserRole
import com.example.ui.state.ActiveModal
import com.example.ui.state.CreatorHoodViewModel
import com.example.ui.state.ExploreFilterChip
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class CreatorHoodViewModelTest {

    @Test
    fun `onboarding flow updates role phone and enters workspace`() {
        val vm = CreatorHoodViewModel()
        assertFalse(vm.uiState.value.isOnboarded)

        vm.selectRole(UserRole.BRAND)
        vm.updatePhoneNumber("9876543210")
        assertEquals(UserRole.BRAND, vm.uiState.value.selectedRole)
        assertEquals("9876543210", vm.uiState.value.phoneNumber)

        vm.openOtpModal()
        assertEquals(ActiveModal.OtpVerify, vm.uiState.value.activeModal)

        vm.completeOnboarding()
        assertTrue(vm.uiState.value.isOnboarded)
        assertEquals(ActiveModal.None, vm.uiState.value.activeModal)
    }

    @Test
    fun `explore search and filters narrow campaigns accurately`() {
        val vm = CreatorHoodViewModel()
        assertEquals(3, vm.uiState.value.filteredExploreCampaigns.size)

        vm.toggleExploreFilter(ExploreFilterChip.SKINCARE_BEAUTY)
        assertEquals(1, vm.uiState.value.filteredExploreCampaigns.size)
        assertEquals("Kaveri Botanicals", vm.uiState.value.filteredExploreCampaigns.first().brandName)

        vm.resetExploreFilters()
        vm.updateSearchQuery("UrbanKicks")
        assertEquals(1, vm.uiState.value.filteredExploreCampaigns.size)

        vm.selectExploreSegment(ExploreSegment.BRANDS)
        assertEquals(1, vm.uiState.value.filteredExploreBrands.size)
    }

    @Test
    fun `applying and accepting shortlisted offer updates collabs pipeline`() {
        val vm = CreatorHoodViewModel()
        val initialApplied = vm.uiState.value.appliedCollabs.size
        val initialEscrow = vm.uiState.value.escrowInr

        vm.submitApplicationPitch("exp_kaveri", "Excited to collaborate!")
        assertEquals(initialApplied + 1, vm.uiState.value.appliedCollabs.size)

        vm.acceptShortlistedOffer("short_chai")
        assertEquals(2, vm.uiState.value.activeCollabs.size)
        assertEquals(initialEscrow + 6000, vm.uiState.value.escrowInr)
        assertEquals(CollabPipelineTab.ACTIVE, vm.uiState.value.selectedCollabTab)
    }

    @Test
    fun `community upvote and media kit completion update state`() {
        val vm = CreatorHoodViewModel()
        val initialUpvotes = vm.uiState.value.communityPosts.first().upvotes

        vm.toggleUpvote("post_pune")
        assertEquals(initialUpvotes + 1, vm.uiState.value.communityPosts.first().upvotes)
        assertTrue(vm.uiState.value.communityPosts.first().isUpvoted)

        vm.completeMediaKit("https://instagram.com/reel/test")
        assertEquals(100, vm.uiState.value.profileStrength)
        assertTrue(vm.uiState.value.isVerifiedCreator)
    }
}
