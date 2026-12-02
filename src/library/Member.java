package library;

import java.util.ArrayList;
import java.util.List;

import studentList.Subject;

public class Member {
	
    private int memberNo;
    private String name;
    private List<Book> wishList = new ArrayList<>();
    private List<Book> rentList = new ArrayList<>();
    
	public Member(int memberNo, String name) {

		this.memberNo = memberNo;
		this.name = name;
	}

	public int getMemberNo() {
		return memberNo;
	}

	public void setMemberNo(int memberNo) {
		this.memberNo = memberNo;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public List<Book> getWishList() {
		return wishList;
	}

	public void setWishList(List<Book> wishList) {
		this.wishList = wishList;
	}

	public List<Book> getRentList() {
		return rentList;
	}

	public void setRentList(List<Book> rentList) {
		this.rentList = rentList;
	}

	@Override
	public String toString() {
		return "Member [memberNo=" + memberNo + ", name=" + name + ", wishList=" + wishList + ", rentList=" + rentList
				+ "]";
	}
    
    

}
