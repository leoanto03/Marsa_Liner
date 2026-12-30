<%--
  Cash Payment - add/edit form.
  Thin wrapper that reuses the shared Cash Bank Payment form template. Its own view path
  gives the Cash Payment module a distinct form_code. Payment Type defaults to Cash via
  the ui-router state data (data.paymentType = 'C'), applied by cashbankPaymentAddCtrl.
--%>
<%@ include file="/views/finance/transaction/cashbankPaymentForm.jsp" %>
