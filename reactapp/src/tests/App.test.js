import { fireEvent, render, screen, waitFor, act } from "@testing-library/react";
import { MemoryRouter } from "react-router-dom";
import App from "../App";
import Home from "../components/Home";
import Navbar from "../components/Navbar";
import Footer from "../components/Footer";
import DisplayDonors from "../components/DisplayDonors";
import RegisterForm from "../components/RegisterForm";

test("renders_home_component_with_title_and_description", () => {
  render(<App />);
  const title = screen.getByText("Welcome to Smart Blood Donor System");
  const description = screen.getByText("Register now and save lives by becoming a blood donor!");
  expect(title).toBeInTheDocument();
  expect(description).toBeInTheDocument();
});

test("renders_register_now_button_with_link", () => {
  render(
    <MemoryRouter>
      <Home />
    </MemoryRouter>
  );
  const registerButton = screen.getByText("Register Now");
  expect(registerButton).toBeInTheDocument();
  expect(registerButton.closest("a")).toHaveAttribute("href", "/register");
});

test("renders_navbar_links_and_title", () => {
  render(<App />);
  expect(screen.getByText("Smart Blood Donor")).toBeInTheDocument();
  expect(screen.getByText("Home")).toBeInTheDocument();
  expect(screen.getByText("Donor List")).toBeInTheDocument();
});

test("navbar_links_have_correct_routes", () => {
  render(
    <MemoryRouter>
      <Navbar />
    </MemoryRouter>
  );
  expect(screen.getByText("Home")).toHaveAttribute("href", "/");
  expect(screen.getByText("Donor List")).toHaveAttribute("href", "/donors");
});

test("footer_displays_correct_text", () => {
  render(<Footer />);
  expect(screen.getByText(/Smart Blood Donor. All rights reserved./i)).toBeInTheDocument();
});



test("valid_form_submission_triggers_api_call", async () => {
  render(<RegisterForm />);

  const nameInput = screen.getByPlaceholderText("Enter Name");
  const bloodGroupInput = screen.getByPlaceholderText("Enter Blood Group (e.g. O+, A-)");
  const ageInput = screen.getByPlaceholderText("Enter Age");
  const contactInput = screen.getByPlaceholderText("Enter Contact Number");
  const submitButton = screen.getByText("Submit Application");

  await act(async () => {
    fireEvent.change(nameInput, { target: { value: "Alice" } });
    fireEvent.change(bloodGroupInput, { target: { value: "O+" } });
    fireEvent.change(ageInput, { target: { value: "28" } });
    fireEvent.change(contactInput, { target: { value: "9999999999" } });
  });

  const fetchMock = jest.spyOn(global, "fetch").mockResolvedValue({ ok: true });

  await act(async () => {
    fireEvent.click(submitButton);
  });

  expect(fetchMock).toHaveBeenCalledWith(
    expect.stringContaining("/addDonor"),
    expect.objectContaining({
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: expect.any(String)
    })
  );

  expect(screen.getByText("Thank you for registering as a blood donor!")).toBeInTheDocument();
  fetchMock.mockRestore();
});

test("invalid_form_shows_error_messages", () => {
  render(<RegisterForm />);
  const submitButton = screen.getByText("Submit Application");
  fireEvent.click(submitButton);

  expect(screen.getByText("Name is required")).toBeInTheDocument();
  expect(screen.getByText("Blood Group is required")).toBeInTheDocument();
  expect(screen.getByText("Age is required")).toBeInTheDocument();
  expect(screen.getByText("Contact Number is required")).toBeInTheDocument();
});

test("routing_and_rendering_all_components", () => {
  render(<App />);
  const homeLink = screen.getByText("Home");
  fireEvent.click(homeLink);
  expect(screen.getByText("Welcome to Smart Blood Donor System")).toBeInTheDocument();

  const registerNow = screen.getByText("Register Now");
  fireEvent.click(registerNow);
  expect(screen.getByText("Apply to Become a Donor")).toBeInTheDocument();

  const donorListLink = screen.getByText("Donor List");
  fireEvent.click(donorListLink);
  expect(screen.getByText("Registered Donors")).toBeInTheDocument();
});
