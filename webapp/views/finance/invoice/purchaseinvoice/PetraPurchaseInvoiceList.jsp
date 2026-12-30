<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
   <%@include file="/views/layout/panel-header.jsp"%>
    <input type="hidden" value="${form_code}" id="form_code_id">
    <div class="panel panel-default">
  <div class="panel-body float-left padding-0">
  <div class="table-responsive ">
<table class="table table-striped table-hover dataTable no-footer">

<thead class="dataTables-Main-Head">
<tr>
<th class="width_1"></th>

<th class="sorting" st-sort="invoice_no">PETRA INVOICE NO</th>

<th class="sorting" st-sort="invoice_no">INVOICE NO</th>


<th class="sorting" st-sort="invoice_date">INVOICE DATE</th>

<th class="sorting" st-sort="marsa_vendor_name">SUPPLIER</th>

<th class="sorting" st-sort="total_bc">TOTAL BC</th>

<th class="sorting" st-sort="currency">CURRENCY</th>


</tr>
</thead>


<tbody class="dataTables-Main-Body">

<tr data-ng-class="$index % 2 == 0 ? 'even' : 'odd'"
ng-repeat="objPuInvHdrLstBean in displayedCollection">

<td>
<label class="i-checks m-b-none">
<input type="checkbox" name="post[]">
<i></i>
</label>
</td>

<td>
<a ng-click="view(objPuInvHdrLstBean.petra_invoice)">
<span tooltip="{{objPuInvHdrLstBean.petra_invoice}}" class="tool-tip-span font-blue">
{{objPuInvHdrLstBean.petra_invoice}}
</span>
</a>
</td>

<td>
{{objPuInvHdrLstBean.invoice_no}}
</td>

<td>
{{objPuInvHdrLstBean.invoice_date}}
</td>

<td>
{{objPuInvHdrLstBean.marsa_vendor_name}}
</td>

<td>
{{objPuInvHdrLstBean.total_bc}}
</td>

<td>
{{objPuInvHdrLstBean.currency}}
</td>


</tr>

</tbody>
</table>
</div>
   <footer class="panel-footer panel-footer-list">
     <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
  </div>
  </div>
 </div>
</div>