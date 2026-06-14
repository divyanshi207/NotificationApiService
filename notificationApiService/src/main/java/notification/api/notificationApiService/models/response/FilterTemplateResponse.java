package notification.api.notificationApiService.models.response;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@EqualsAndHashCode(callSuper=true)
@Data
public class FilterTemplateResponse extends BaseTemplateResponse<TemplateResponseDTO,Long > {
    public FilterTemplateResponse(List<TemplateResponseDTO> templateResponseDTOS, final boolean hasMoreElement,
                                  final Long totalCount) {
        setData(templateResponseDTOS);
        setTotalCount(totalCount);
        setHasMoreElement(hasMoreElement);
    }
}
