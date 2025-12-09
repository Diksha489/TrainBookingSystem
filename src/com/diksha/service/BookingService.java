package com.diksha.service;

import java.util.List;

import com.diksha.beans.HistoryBean;
import com.diksha.beans.TrainException;

public interface BookingService {

	public List<HistoryBean> getAllBookingsByCustomerId(String customerEmailId) throws TrainException;

	public HistoryBean createHistory(HistoryBean bookingDetails) throws TrainException;

}
