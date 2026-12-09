package org.hamza.web.doa;

import java.io.Serializable;

public interface ICartItems extends Serializable {
    
	public boolean addToCart();
	public boolean removeFromCart();
	
}
