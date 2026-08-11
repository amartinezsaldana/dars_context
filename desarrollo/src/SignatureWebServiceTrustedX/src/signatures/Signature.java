package signatures;

public interface  Signature {
	public Object sign(byte[] digestValue) throws Exception;

	public Object verify(byte[] digestValue, byte[] cadesTSignature) throws Exception;

	public Object update(byte[] digestValue, byte[] cadesTSignature) throws Exception;
}