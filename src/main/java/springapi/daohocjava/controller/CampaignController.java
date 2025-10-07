package springapi.daohocjava.controller;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import springapi.daohocjava.model.dto.request.CampaignActionDTO;
import springapi.daohocjava.model.dto.request.CampaignDTO;
import springapi.daohocjava.model.dto.request.CampaignSearchDTO;
import springapi.daohocjava.model.dto.response.CampaignResponse;
import springapi.daohocjava.model.dto.response.PaginationResponse;
import springapi.daohocjava.service.impl.CampaignActionServiceImpl;
import springapi.daohocjava.service.impl.CampaignServiceImpl;
import springapi.daohocjava.utils.MethodResult;


import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/campaigns")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class CampaignController {
    CampaignServiceImpl campaignService;
    CampaignActionServiceImpl campaignActionService;

    //Tạo mới chiến dịch
    @PostMapping
    public ResponseEntity<Object> createCampaign(@RequestBody CampaignDTO campaignDTO) {
        campaignService.createCampaign(campaignDTO);
        return ResponseEntity.ok().body(MethodResult.success());
    }

    //Cập nhật chiến dịch
    @PutMapping("/{campaignId}")
    public ResponseEntity<Object> updateCampaign(@PathVariable UUID campaignId, @RequestBody CampaignDTO campaignDTO) {
        campaignService.updateCampaign(campaignId, campaignDTO);
        return ResponseEntity.ok().body(MethodResult.success());
    }

    //Xóa chiến dịch
    @DeleteMapping("/{campaignId}")
    public ResponseEntity<Object> deleteCampaign(@PathVariable UUID campaignId) {
        campaignService.deleteCampaign(campaignId);
        return ResponseEntity.ok().body(MethodResult.success());
    }

    //Thông tin chiến dịch và chi tiết hành động chiến dịch
    @GetMapping("/{campaignId}")
    public ResponseEntity<Object> getCampaign(@PathVariable UUID campaignId) {
        CampaignResponse campaignResponse = campaignService.getCampaign(campaignId);
        return ResponseEntity.ok().body(MethodResult.success(campaignResponse));
    }

    //Danh sách chiến dịch
    @GetMapping
    public ResponseEntity<Object> getListCampaign() {
        List<CampaignResponse> listCampaignResponse = campaignService.getListCampaign();
        return ResponseEntity.ok().body(MethodResult.success(listCampaignResponse, (long) listCampaignResponse.size()));
    }

    //Tìm kiếm chiến dịch
    @GetMapping("/search")
    public ResponseEntity<Object> searchCampaign(@RequestBody CampaignSearchDTO searchDTO) {
        Page<CampaignResponse> pageResponse = campaignService.searchCampaign(searchDTO);
        PaginationResponse<CampaignResponse> paginationResponse = new PaginationResponse<>(pageResponse);
        return ResponseEntity.ok().body(MethodResult.success(paginationResponse));
    }

    //Lấy danh sách chiến dịch mà user phải tham gia
    @GetMapping("/assigned")
    public ResponseEntity<Object> getAssignedCampaigns(@RequestBody CampaignSearchDTO searchDTO) {
        Page<CampaignResponse> pageResponse = campaignService.getCampaignsForUser(searchDTO);
        PaginationResponse<CampaignResponse> paginationResponse = new PaginationResponse<>(pageResponse);
        MethodResult result = MethodResult.success(paginationResponse, pageResponse.getTotalElements());
        result.setMessage("Lấy danh sách chiến dịch mà user phải tham gia thành công");

        return ResponseEntity.ok().body(result);
    }


    @PostMapping("/{id}/actions/{actionId}/submissions")
    public ResponseEntity<Object> createCampaignActionSubmission(@RequestBody CampaignActionDTO campaignActionDTO) {
        campaignActionService.createCampaignActionSubmission(campaignActionDTO);
        return ResponseEntity.ok().body(MethodResult.success());
    }
}