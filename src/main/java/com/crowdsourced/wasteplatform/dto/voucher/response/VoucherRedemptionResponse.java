package com.crowdsourced.wasteplatform.dto.voucher.response;

import java.time.Instant;
import java.util.UUID;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class VoucherRedemptionResponse {
    UUID redemptionId;
    UUID voucherId;
    String voucherTitle;
    String redeemCode;
    Instant redeemedAt;
    String status;
    String note;
}
