<%--
  Bank Payment - list page.
  Thin wrapper that reuses the shared Cash Bank Payment list template. Having its own
  view path lets CommonPagesController resolve a distinct form_code for the Bank Payment
  module. The Cash/Bank discriminator itself is supplied by the ui-router state data
  (data.paymentType = 'B'), read by cashbankPaymentCtrl.
--%>
<%@ include file="/views/finance/transaction/cashbankPaymentList.jsp" %>
