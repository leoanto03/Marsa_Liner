<%--
  Cash Payment - draft list page.
  Thin wrapper reusing the shared Cash Bank Payment draft-list template; its own view path
  gives the Cash Payment module a distinct form_code. Drafts are filtered to Cash via the
  ui-router state data (data.paymentType = 'C'), read by cashBankPaymentListDraftCtrl.
--%>
<%@ include file="/views/finance/transaction/cashBankPaymentDraftList.jsp" %>
