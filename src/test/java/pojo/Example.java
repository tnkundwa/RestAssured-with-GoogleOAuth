
package pojo;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Example {

    @JsonProperty("id")
    private String id;
    @JsonProperty("threadId")
    private String threadId;
    @JsonProperty("labelIds")
    private List<String> labelIds;
    @JsonProperty("snippet")
    private String snippet;
    @JsonProperty("payload")
    private Payload payload;
    @JsonProperty("sizeEstimate")
    private Integer sizeEstimate;
    @JsonProperty("historyId")
    private String historyId;
    @JsonProperty("internalDate")
    private String internalDate;

//    @JsonProperty("id")
//    public String getId() {
//        return id;
//    }
//
//    @JsonProperty("id")
//    public void setId(String id) {
//        this.id = id;
//    }
//
//    @JsonProperty("threadId")
//    public String getThreadId() {
//        return threadId;
//    }
//
//    @JsonProperty("threadId")
//    public void setThreadId(String threadId) {
//        this.threadId = threadId;
//    }
//
//    @JsonProperty("labelIds")
//    public List<String> getLabelIds() {
//        return labelIds;
//    }
//
//    @JsonProperty("labelIds")
//    public void setLabelIds(List<String> labelIds) {
//        this.labelIds = labelIds;
//    }
//
//    @JsonProperty("snippet")
//    public String getSnippet() {
//        return snippet;
//    }
//
//    @JsonProperty("snippet")
//    public void setSnippet(String snippet) {
//        this.snippet = snippet;
//    }
//
//    @JsonProperty("payload")
//    public Payload getPayload() {
//        return payload;
//    }
//
//    @JsonProperty("payload")
//    public void setPayload(Payload payload) {
//        this.payload = payload;
//    }
//
//    @JsonProperty("sizeEstimate")
//    public Integer getSizeEstimate() {
//        return sizeEstimate;
//    }
//
//    @JsonProperty("sizeEstimate")
//    public void setSizeEstimate(Integer sizeEstimate) {
//        this.sizeEstimate = sizeEstimate;
//    }
//
//    @JsonProperty("historyId")
//    public String getHistoryId() {
//        return historyId;
//    }
//
//    @JsonProperty("historyId")
//    public void setHistoryId(String historyId) {
//        this.historyId = historyId;
//    }
//
//    @JsonProperty("internalDate")
//    public String getInternalDate() {
//        return internalDate;
//    }
//
//    @JsonProperty("internalDate")
//    public void setInternalDate(String internalDate) {
//        this.internalDate = internalDate;
//    }

}
