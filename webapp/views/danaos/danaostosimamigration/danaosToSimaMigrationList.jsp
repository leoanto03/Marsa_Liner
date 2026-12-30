<style type="text/css">

.invoiceTabs{background-color:#3B8A8A;}
.lpoTabs{background-color:#3B8A8A;}
</style>
<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
<div class="panel panel-default panel-default-form">
  <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb inline-block padding-left-10">
  
    <li>
     <a>Danaos</a>
    </li>
    <li>
     <a>Danaos To Sima Migration</a>
    </li>
   </ol>
  </div>
	
    <input type="hidden" value="${form_code}" id="form_code_id">
     <ul  class="nav nav-tabs" role="tablist">
                <li><a style="background-color: #cccc10;" ng-click="pushLpoListToRowCollection()" >
                    LPO List</a></li>
                <li><a style="background-color: #cc7110;" ng-click="pushInvoiceListToRowCollection()"
                   >INVOICE LIST</a></li>
               
            </ul>
		 <div role="tabpanel"   ng-show="tab == 'LPO'" >
			<div class="panel panel-default panel-default-list" st-table="displayedCollection1" st-safe-src="danaosToSimaMigrationLpoList">
	   <%@include file="/views/layout/panel-header.jsp"%>
				<div class="panel-body float-left padding-0">
				   <div class="table-responsive ">
				    <table class="table table-striped table-hover dataTable no-footer">
				     <thead class="dataTables-Main-Head">
				      <tr>
				       <th class="sorting width_10" st-sort="lpoCode">LPO Code</th>
				       <th class="sorting width_8" st-sort="lpoDate">LPO Date</th>
				       <th class="sorting width_9" st-sort="documentNo">Document No</th>
				       <th class="sorting width_10" st-sort="vesselName">Vessel</th>
				       <th class="sorting width_9" st-sort="orderPort">Order Port</th>
				       <th class="sorting width_10" st-sort="department">Department</th>
				       <th class="sorting width_20" st-sort="supplier">Supplier</th>
				       <th class="sorting width_8" st-sort="currency">Currency</th>
				       <th class="sorting width_6" st-sort="exchangeRate">Exchange Rate</th>
				       <th class="width_1 visible-left">
				       <label class="i-checks m-b-none">
				         <input type="checkbox" id="lpochkAll" ng-model="lpochkAll" ng-change="checkLpoAll(lpochkAll)"  >
				        <i></i>
				        </label>
				       </th>
                       
				      </tr>
				     </thead>
				     <tbody class="dataTables-Main-Body">
				      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="lDanaosToSimaMigrationBeanLPO in displayedCollection1">
				       <td>  <a href="#/danaosToSimaMigration/lpo/view/{{lDanaosToSimaMigrationBeanLPO.lpoCode}}">
         <span tooltip="{{lDanaosToSimaMigrationBeanLPO.lpoCode}}" class="tool-tip-span font-blue text-nowrap">{{lDanaosToSimaMigrationBeanLPO.lpoCode}}</span>
           </td>
				       <td class="text-right">{{lDanaosToSimaMigrationBeanLPO.lpoDate}}</td>
				       <td>{{lDanaosToSimaMigrationBeanLPO.documentNo}}</td>
				       <td>{{lDanaosToSimaMigrationBeanLPO.vesselName}}</td>
				       <td>{{lDanaosToSimaMigrationBeanLPO.orderPort}}</td>
				       <td>{{lDanaosToSimaMigrationBeanLPO.department}}</td>
				       <td>{{lDanaosToSimaMigrationBeanLPO.supplier}}</td>
				       <td>{{lDanaosToSimaMigrationBeanLPO.currency}}</td>
				       <td class="text-right">{{lDanaosToSimaMigrationBeanLPO.exchangeRate}}</td>
				       <td class="visible-left">
				        <label class="i-checks m-b-none">
				         <input type="checkbox" name="lpoCheck" ng-model="lDanaosToSimaMigrationBeanLPO.lpoCheck" ng-click="checkLpoSupplier(lDanaosToSimaMigrationBeanLPO.lpoCode,lDanaosToSimaMigrationBeanLPO.lpoCheck,lDanaosToSimaMigrationBeanLPO)">
				         <i></i>
				        </label>
				       </td>           
                       
				      </tr>
				     </tbody>
				    </table>
				   </div>
				   <div class="form-actions">
			       		<div class="row">
					        <div class="col-md-12 visible-left">
					          <security:authorize access="hasRole('${form_code}_${add}')">
					         	<button class="btn btn-success" ng-click="saveDanaosToSimaMigrateLpoList(lDanaosToSimaMigrationBeanLPO)" type="button">
					                 <i class="fa fa-save"></i> Migrate LPO
					         	</button>
					         	</security:authorize>
					        </div>
			       		</div>
			      </div>
				  </div>
				  </div>
			</div>
			 <div role="tabpanel"   ng-show="tab == 'invoice'" >
			<div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="danaosToSimaMigrationPinList">
	   <%@include file="/views/layout/panel-header.jsp"%>
				<div class="panel-body float-left padding-0">
				   <div class="table-responsive ">
				    <table class="table table-striped table-hover dataTable no-footer">
				     <thead class="dataTables-Main-Head">
				      <tr>
				       <th class="sorting width_10" st-sort="invoiceCode">Invoice Code</th>
				       <th class="sorting width_9" st-sort="invoiceDate">Invoice Date</th>
				       <th class="sorting width_9" st-sort="invoiceDocumentNo">Document No</th>
				       <th class="sorting width_10" st-sort="invoiceOrderCode">Order Code</th>
				       <th class="sorting width_10" st-sort="invoiceVessel">Vessel</th>
				       <th class="sorting width_9" st-sort="deliveryPort">Delivery Port</th>
				       <th class="sorting width_10" st-sort="invoiceDepartment">Department</th>
				       <th class="sorting width_20" st-sort="invoiceSupplier">Supplier</th>
				       <th class="sorting width_8" st-sort="invoiceCurrency">Currency</th>
				       <th class="sorting width_6" st-sort="invoiceExchangeRate">Exchange Rate</th>
           
				       <th class="width_1 visible-left">
				        <label class="i-checks m-b-none">				        
                          <input type="checkbox" id="lpochkAll" ng-model="pinChkAll" ng-change="checkPinAll(pinChkAll)"  >
				         <i></i>
				        </label>
				       </th>
                    <!--   <th class="sorting width_6" st-sort="exchangeRate">Action</th> -->
				      </tr>
				     </thead>
				     <tbody class="dataTables-Main-Body">
				      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="lDanaosToSimaMigrationBeanInvoice in displayedCollection">
				       <td><a href="#/danaosToSimaMigration/pin/view/{{lDanaosToSimaMigrationBeanInvoice.invoiceCode}}">
         <span tooltip="{{lDanaosToSimaMigrationBeanInvoice.invoiceCode}}" class="tool-tip-span font-blue text-nowrap">{{lDanaosToSimaMigrationBeanInvoice.invoiceCode}}</span>
        </a></td>
				       <td class="text-right">{{lDanaosToSimaMigrationBeanInvoice.invoiceDate}}</td>
				       <td>{{lDanaosToSimaMigrationBeanInvoice.invoiceDocumentNo}}</td>
				       <td>{{lDanaosToSimaMigrationBeanInvoice.invoiceOrderCode}}</td>
				       <td>{{lDanaosToSimaMigrationBeanInvoice.invoiceVessel}}</td>
				       <td>{{lDanaosToSimaMigrationBeanInvoice.deliveryPort}}</td>
				       <td>{{lDanaosToSimaMigrationBeanInvoice.invoiceDepartment}}</td>
				       <td>{{lDanaosToSimaMigrationBeanInvoice.invoiceSupplier}}</td>
				       <td>{{lDanaosToSimaMigrationBeanInvoice.invoiceCurrency}}</td>
				       <td class="text-right">{{lDanaosToSimaMigrationBeanInvoice.invoiceExchangeRate}}</td>
				       <td class="visible-left">
				         <label class="i-checks m-b-none">
                          <input type="checkbox" id="invoiceCheck" ng-model="lDanaosToSimaMigrationBeanInvoice.invoiceCheck"  >
                          <i></i>
                         </label>
				       </td>
                       <td class=" td-actions text-center visible-left">
                        <%-- <security:authorize access="hasRole('${form_code}_${modify}')"> --%>
                         <span>
                          <i class="fa  fa-pencil text-success text" data-ng-click="editPIN(lDanaosToSimaMigrationBeanInvoice.invoiceCode,$index)"></i>
                         </span>
                        <%-- </security:authorize> --%>                        
                       </td>
				      </tr>
				     </tbody>
				    </table>
				   </div>
				   <div class="form-actions">
		       		<div class="row">
				        <div class="col-md-12 visible-left">
				          <security:authorize access="hasRole('${form_code}_${add}')">
				         	<button class="btn btn-success" ng-click="saveDanaosToSimaMigrateInvoice()" type="button">
				                 <i class="fa fa-save"></i> Migrate PIN
				         	</button>
				         	</security:authorize>
				        </div>
		       		</div>
			      </div>
				</div>
				</div>
		</div>
		
		</div>
	</div>
