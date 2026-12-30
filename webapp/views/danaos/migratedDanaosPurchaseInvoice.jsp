<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
  <%@include file="/views/layout/panel-header.jsp"%>
  <div class="panel-body float-left padding-0">
	<div class="table-responsive">
       <table class="table table-striped table-hover dataTable no-footer"  >
     	<thead class="dataTables-Main-Head">
   		  <tr>
	   		   <th class="width_3 sorting" st-sort="invoiceNo">Invoice No</th>
	           <th class="width_3 sorting" ng-show="true" st-sort="purchaseNo">Purchase No</th>
	           <th class="width_3 sorting" ng-show="true" st-sort="datePin">Date</th>
	           <th class="width_3 sorting" ng-show="true" st-sort="supplier">Supplier</th>
	           <th class="width_3 sorting" ng-show="true" st-sort="description">Description</th>
	           <th class="width_3 sorting" ng-show="true" st-sort="amount">Amount Local</th>
	           <th class="width_3 sorting" ng-show="true" st-sort="amountUSD">Amount USD</th>
          </tr>
  		</thead>
  		<tbody class="dataTables-Main-Body">
  		<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="danaosPurInvoice in displayedCollection">
  			<td>
  			<a href="#/Danaos/danaosPinView/{{danaosPurInvoice.invoiceNo}}">
	             <span tooltip="{{danaosPurInvoice.invoiceNo}}" class="tool-tip-span font-blue">{{danaosPurInvoice.invoiceNo}}</span>
	         </a>
	        </td>
	        <td>
	              <span class="tool-tip-span">{{danaosPurInvoice.purchaseNo}}</span>
	        </td>
	        <td>
	             <span class="tool-tip-span">{{danaosPurInvoice.datePin}}</span>
	        </td>
	        <td>
	              <span class="tool-tip-span">{{danaosPurInvoice.supplier}}</span>
	        </td>
	        <td>
	             <span class="tool-tip-span">{{danaosPurInvoice.description}}</span>
	        </td>
	        <td>
	              <span class="tool-tip-span">{{danaosPurInvoice.amount}}</span>
	        </td>
	        <td>
	             <span class="tool-tip-span">{{danaosPurInvoice.amountUSD}}</span>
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
  	