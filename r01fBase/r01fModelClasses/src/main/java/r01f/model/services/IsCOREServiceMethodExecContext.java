package r01f.model.services;

public interface IsCOREServiceMethodExecContext {

    public default <C extends IsCOREServiceMethodExecContext> C as(final Class<C> type) {
        return type.cast(this);
    }

/////////////////////////////////////////////////////////////////////////////////////////
//		
/////////////////////////////////////////////////////////////////////////////////////////	
	public interface HasCOREServiceMethodExecContext {

        public IsCOREServiceMethodExecContext getExecContext();

        public default void setExecContext(final IsCOREServiceMethodExecContext ctx) {
            throw new UnsupportedOperationException("setExecContext is not implemented in " + this.getClass());
        }
    }
}
