package level3;

public class Library {
	private Books[] books;
		private int count;
		public Library(int capacity) {
			this.books=new Books[capacity];
			this.count=0;
		}
			public boolean addBooks(Books b) {
				if(b==null || count>=books.length) {
					System.out.println("Сан дүүрсэн: " + (b !=null ? b.getTitle() : ""));
					return false;
				}
				books[count++]=b;
				System.out.println("Нэмлээ: "+ b.getTitle());
				return true;
			}
			public Books findByTitle(String title) {
				if(title == null) {
					return null;
				}
				for(int i=0; i<count; i++) {
					if(books[i] !=null && title.equals(books[i].getTitle())) {
						return books[i];
					}
				}
				return null;
			}
			public boolean borrow(String title) {
				Books found = findByTitle(title);
				if(found == null) {
					System.out.println("Зээлэх \"" + title + "\" : олдсонгүй");
					return false;
				}
				if(found.isBorrowed()) {
					System.out.println("Зээлэх \""+ title + "\": аль хэдийн зээлэгдсэн");
					return false;
				}
				found.setBorrowed(true); 
					System.out.println("Зээлэх \""+ title + "\": амжилттай");
					return true;
				}
				public int countAvailable() {
					int available=0;
					for (int i=0; i<count; i++) {
						if(books[i] !=null && !books[i].isBorrowed()) {
							available++;
						}
					}
					return available;
				}
				public static void main(String[] args) {
					Library lib=new Library(3);
					lib.addBooks(new Books("Java "));
					lib.addBooks(new Books("Алгоритм"));
					lib.addBooks(new Books("Өгөгдлийн сан"));
					lib.addBooks(new Books("Сүлжээ"));
					lib.borrow("Алгоритм");
					lib.borrow("Физик");
					System.out.println("Байгаа ном: "+ lib.countAvailable() + "/"+ lib.count);
				}
			}
		
