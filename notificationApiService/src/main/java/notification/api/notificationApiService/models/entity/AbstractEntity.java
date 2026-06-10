package notification.api.notificationApiService.models.entity;

import lombok.Data;
import notification.api.notificationApiService.utils.CommonUtils;

@Data

public abstract class AbstractEntity {
    public Long createdAt;
    public Long updatedAt;

    public void entityCreated() {
        setCreatedAt(CommonUtils.getCurrentTimeInMillis());
        setUpdatedAt(CommonUtils.getCurrentTimeInMillis());
    }
    public void entityUpdated() {
        setUpdatedAt(CommonUtils.getCurrentTimeInMillis());
    }
}
