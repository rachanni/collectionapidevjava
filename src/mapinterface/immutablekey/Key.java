package mapinterface.immutablekey;

import java.util.Objects;

//
//!!!!! This an example of an antipattern !!!!!!
//!!! do not do this in your production code !!!
//

public class Key {

		private String key;
		
		public Key(String key) {
			
			this.key= key;
		}
		
		public String getKey() {
			
			return key;
		}
		
		public void setKey(String key) {
			
			this.key= key;
		}
		
		
		@Override
		public String toString() {
			
			return key;
		}
		
		@Override
		public boolean equals(Object o) {
			
			if(this == o) {
				return true;
			}
			
			if( o == null || this.getClass() != o.getClass()) {
				
				return false;
			}
			
			Key key= (Key)o;
			
			return Objects.equals(this.key, key.key);
		}
		
		@Override
		public int hashCode() {
			
			return key.hashCode();
		}
	
}
