package com.prepsphere.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.prepsphere.model.Company;
import com.prepsphere.utility.DBConnection;

public class CompanyDAO {

	public boolean addCompany(Company company) {

		boolean status = false;

		String query = "INSERT INTO companies(company_name, location, package_lpa) VALUES(?,?,?)";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(query)) {

			ps.setString(1, company.getCompanyName());
			ps.setString(2, company.getLocation());
			ps.setDouble(3, company.getPackageLpa());

			int rows = ps.executeUpdate();

			if (rows > 0) {
				status = true;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return status;
	}

	public List<Company> getAllCompanies() {

		List<Company> companies = new ArrayList<>();

		String query = "SELECT * FROM companies";

		try (Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(query);
				ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {

				Company company = new Company();

				company.setCompanyId(rs.getInt("company_id"));

				company.setCompanyName(rs.getString("company_name"));

				company.setLocation(rs.getString("location"));

				company.setPackageLpa(rs.getDouble("package_lpa"));

				companies.add(company);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return companies;
	}

	public boolean deleteCompany(int companyId) {

		boolean status = false;

		String query = "DELETE FROM companies WHERE company_id=?";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(query)) {

			ps.setInt(1, companyId);

			int rows = ps.executeUpdate();

			if (rows > 0) {
				status = true;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return status;
	}

	public Company getCompanyById(int companyId) {

		Company company = null;

		String query = "SELECT * FROM companies WHERE company_id=?";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(query)) {

			ps.setInt(1, companyId);

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {

				company = new Company();

				company.setCompanyId(rs.getInt("company_id"));

				company.setCompanyName(rs.getString("company_name"));

				company.setLocation(rs.getString("location"));

				company.setPackageLpa(rs.getDouble("package_lpa"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return company;
	}

	public boolean updateCompany(Company company) {

		boolean status = false;

		String query = "UPDATE companies SET company_name=?, location=?, package_lpa=? WHERE company_id=?";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(query)) {

			ps.setString(1, company.getCompanyName());

			ps.setString(2, company.getLocation());

			ps.setDouble(3, company.getPackageLpa());

			ps.setInt(4, company.getCompanyId());

			int rows = ps.executeUpdate();

			if (rows > 0) {
				status = true;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return status;
	}
}
