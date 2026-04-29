package com.djongjukung.resource;

import com.djongjukung.dto.PaginationResponse;
import com.djongjukung.entity.MstPricingTiersEntity;
import com.djongjukung.service.MstPricingTiersService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/api/pricing-tiers")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class MstPricingTiersResource {

    @Inject
    MstPricingTiersService service;

    /**
     * GET /api/pricing-tiers?page=1&size=10
     *
     * @param page current page (1-based), default = 1
     * @param size max data per page, default = 10
     */
    @GET
    public Response getAll(
            @QueryParam("page") @DefaultValue("1") int page,
            @QueryParam("size") @DefaultValue("10") int size) {

        PaginationResponse<MstPricingTiersEntity> result = service.getAll(page, size);
        return Response.ok(result).build();
    }
}
