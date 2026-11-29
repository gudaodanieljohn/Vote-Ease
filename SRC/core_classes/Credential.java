import java.util.Random;

public class Credential {
    private int credentialId;
    private String credentialCode;
    private Boolean isUsed;

    public Credential(int credentialId, String credentialCode, Boolean isUsed) {
        this.credentialId = credentialId;
        this.credentialCode = credentialCode;
        this.isUsed = isUsed;
    }

    public int getCredentialId() { return credentialId; }
    public String getCredentialCode() { return credentialCode; }
    public Boolean getIsUsed() { return isUsed; }

    public void generateCredential() {
        credentialCode = String.format("%06d", new Random().nextInt(1000000));
        isUsed = false;
    }

    public boolean validateCredential() {
        return !isUsed;
    }

    public void markAsUsed() {
        isUsed = true;
    }
}
