
package pojo;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Payload {

    @JsonProperty("partId")
    private String partId;
    @JsonProperty("mimeType")
    private String mimeType;
    @JsonProperty("filename")
    private String filename;
    @JsonProperty("headers")
    private List<Header> headers;
    @JsonProperty("body")
    private Body body;
    @JsonProperty("parts")
    private List<Part> parts;

    @JsonProperty("partId")
    public String getPartId() {
        return partId;
    }

    @JsonProperty("partId")
    public void setPartId(String partId) {
        this.partId = partId;
    }

    @JsonProperty("mimeType")
    public String getMimeType() {
        return mimeType;
    }

    @JsonProperty("mimeType")
    public void setMimeType(String mimeType) {
        this.mimeType = mimeType;
    }

    @JsonProperty("filename")
    public String getFilename() {
        return filename;
    }

    @JsonProperty("filename")
    public void setFilename(String filename) {
        this.filename = filename;
    }

    @JsonProperty("headers")
    public List<Header> getHeaders() {
        return headers;
    }

    @JsonProperty("headers")
    public void setHeaders(List<Header> headers) {
        this.headers = headers;
    }

    @JsonProperty("body")
    public Body getBody() {
        return body;
    }

    @JsonProperty("body")
    public void setBody(Body body) {
        this.body = body;
    }

    @JsonProperty("parts")
    public List<Part> getParts() {
        return parts;
    }

    @JsonProperty("parts")
    public void setParts(List<Part> parts) {
        this.parts = parts;
    }

}
