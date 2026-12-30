<%--
  Bank Payment - draft list page.
  Thin wrapper reusing the shared Cash Bank Payment draft-list template; its own view path
  gives the Bank Payment module a distinct form_code. Drafts are filtered to Bank via the
  ui-router state data (data.paymentType = 'B'), read by cashBankPaymentListDraftCtrl.
--%>
<%@ include file="/views/finance/transaction/cashBankPaymentDraftList.jsp" %>
