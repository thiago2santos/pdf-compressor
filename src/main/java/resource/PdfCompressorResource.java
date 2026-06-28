package resource;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;
import service.PdfCompressorService;

import java.io.*;

@Path("/pdf")
public class PdfCompressorResource {

    @POST
    @Path("/compress")
    @Consumes(MediaType.APPLICATION_OCTET_STREAM)
    @Produces(MediaType.APPLICATION_OCTET_STREAM)
    public Response compressPdf(InputStream input) throws Exception {

        File inputFile = File.createTempFile("input", ".pdf");
        File outputFile = File.createTempFile("output", ".pdf");

        try (OutputStream os = new FileOutputStream(inputFile)) {
            input.transferTo(os);
        }

        var service = new PdfCompressorService();
        service.compress(inputFile.getAbsolutePath(), outputFile.getAbsolutePath());

        return Response.ok(new FileInputStream(outputFile))
                .header("Content-Disposition", "attachment; filename=compressed.pdf")
                .build();
    }
}