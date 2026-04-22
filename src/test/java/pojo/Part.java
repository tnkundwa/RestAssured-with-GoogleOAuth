
package pojo;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Part {

    @JsonProperty("partId")
    private String partId;
    @JsonProperty("mimeType")
    private String mimeType;
    @JsonProperty("filename")
    private String filename;
    @JsonProperty("headers")
    private List<Header__1> headers;
    @JsonProperty("body")
    private Body__1 body;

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
    public List<Header__1> getHeaders() {
        return headers;
    }

    @JsonProperty("headers")
    public void setHeaders(List<Header__1> headers) {
        this.headers = headers;
    }

    @JsonProperty("body")
    public Body__1 getBody() {
        return body;
    }

    @JsonProperty("body")
    public void setBody(Body__1 body) {
        this.body = body;
    }

}
