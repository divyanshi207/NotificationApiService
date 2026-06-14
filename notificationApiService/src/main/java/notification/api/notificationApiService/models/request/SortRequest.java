package notification.api.notificationApiService.models.request;

import lombok.Data;

@Data
public class SortRequest {
    private String sortKey;
    private SortType sortType;


}
