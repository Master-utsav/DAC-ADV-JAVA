package org.hamza.web.doa;

import java.io.Serializable;

public interface ICart extends Serializable {
	public boolean createUserCart(int userId);
}
