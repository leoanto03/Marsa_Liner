<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<style>
.table>tbody>tr>td, .table>tfoot>tr>td {
    padding: 4px 10px;
}
.table>thead>tr>th {
    padding: 8px 10px 8px 10px;
}
</style>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayCollection" st-safe-src="rowCollection">
  <%@include file="/views/layout/panel-header.jsp"%>
  <div class="panel-body padding-0" style="font-size:smaller;">
    <div class="form-body form-horizontal">
			 <div class="row m-t-sm">				
				<div class="col-sm-12 col-md-12 col-lg-11 ">
					<button class="btn btn-primary pull-right" type="button"
						data-ng-click="viewPOConfirmList();">
						Approved List
					</button>
				</div>
			</div> 
		</div>
   <div class="table-responsive ">
    <table class="table table-striped b-t b-light table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
     <!--   <th class="width_1"></th> -->
       <th class="sorting width_5 text-center" st-sort="bunkerConf">Survey Code</th>
       <th class="sorting width_5 text-center" st-sort="bunkerNo">Bunker Confirmation.No</th>
       <th class="sorting width_4 text-center" st-sort="supplierName">Surveyor</th>
       <!--  <th class="sorting width_8 text-center" st-sort="supplierDate">SUPPLIER DATE</th> -->
       <th class="sorting width_4 text-center" st-sort="vessel">Vessel</th>
       <th class="sorting width_4 text-center" st-sort="voyage">Voyage</th>
       <th class="sorting width_3 text-center" st-sort="port">Port</th>
       <th class="sorting width_3 text-center" st-sort="type">Type of Survey</th>
         <th class="sorting width_3 text-center" st-sort="nominationDate">Date of Survey</th>
                 <th class="sorting width_2 text-center" st-sort="invoiceNo">Invoice No</th>
  
       <th class="sorting width_4 text-center" st-sort="surveyorFee">Surveyor Fee</th>
       <th class="sorting width_4 text-center" st-sort="currencyCode">Currency</th>
     <th class="sorting width_4 text-center" st-sort="remarks">Remarks</th>
     <th class="sorting width_4 text-center" st-sort="verifyRemarks">Verify Remarks</th>
       <th class="sorting width_4 text-center" st-sort="verifyFlag">Verify Flag</th>
       <th class="sorting width_12">Files</th>
             <th class="width_1 text-center">Action</th>
      </tr>
     </thead>
     <tbody>
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="(trIndex,objItem) in displayCollection" class="purchase_order_cls">
       <!-- <td class="width_1 text-center">
        <label class="i-checks m-b-none">
         <input type="checkbox" name="selectedTypes[]" ng-checked="selection.indexOf(objItem.bunkerConf) > -1" value="{{objItem.bunkerConf}}"
          ng-click="toggleSelection(objItem.bunkerConf)" class="bulk-delete">
         <i></i>
        </label>
       </td>  -->
           <td class="width_4 text-center" ng-bind="objItem.bunkerConf"></td>
     <td class="width_4 text-center" ng-bind="objItem.bunkerNo"></td>
        <td class="width_4 text-center" ng-bind="objItem.supplierName"></td>
        <td class="width_4 text-left">{{objItem.vesselId}} - {{objItem.vessel}}</td>
 		<!-- <td class="width_8 text-center">{{objItem.supplierDate}}</td> -->
        <td class="width_4 text-left" ng-bind="objItem.voyage"></td>
        <td class="width_3 text-left" ng-bind="objItem.port"></td>
          <td class="width_3 text-left" ng-bind="objItem.type"></td>
                  <td class="width_3 text-left" ng-bind="objItem.nominationDate"></td>
  <!--       <td class="width_2 text-right" ng-bind="objItem.foQty  | number : 4"></td>
        <td class="width_2 text-right" ng-bind="objItem.goQty  | number : 4"></td>
        <td class="width_2 text-right" ng-bind="objItem.foPrice  | number : 2"></td>
        <td class="width_2 text-right" ng-bind="objItem.goPrice  | number : 2"></td>
        <td class="width_2 text-right" ng-bind="objItem.foValue  | number : 2"></td>
        <td class="width_2 text-right" ng-bind="objItem.goValue  | number : 2"></td>
        
        <td class="width_2 text-right" ng-bind="objItem.totalBargingFee  | number : 2"></td> -->
             <td class="width_4 text-right" ng-bind="objItem.invoiceNo"></td>
        <td class="width_4 text-right" ng-bind="objItem.surveyorFee  | number : 2"></td>
        <td class="width_4 text-right" ng-bind="objItem.currencyCode"></td>
        <td class="width_4 text-right" ng-bind="objItem.remarks"></td>
  <td class="width_4 text-left">
        	<span ng-if="objItem.verifyRemarks!=null" ng-bind="objItem.verifyRemarks"></span>
        	<input type="text" class="form-control input-sm" ng-if="objItem.verifyRemarks==null"
        	 id="remarks{{trIndex}}" />
        </td>        
        <td class="width_4 text-center">
			<button class="btn btn-success" ng-if="objItem.verifyRemarks==null && objItem.verifyview=='Verify'" ng-click="verify(objItem,trIndex)">Verify</button>
			<i class="glyphicon glyphicon-remove-sign text-danger-dker text" ng-if="objItem.verifyRemarks=='BUNKER CANCELLED'"></i>
			<i class="glyphicon glyphicon-ok-sign text-success text" ng-if="objItem.verifyRemarks!='BUNKER CANCELLED'&& objItem.verifyFlag=='Y'"></i>
		</td>
		<td>
		                    	<div class="" ng-repeat="(tIndex, filelist) in objItem.files">
								<a id="tbnewExport{{tIndex}}" style="display: none"
											href="{{filelist.filepath}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>
											{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex,filelist.filepath,filelist.filename)" style="color:green">{{filelist.filename}}</a>
								</div>
							</td>
		
     	<td class="td-actions text-center width_1">
		   <security:authorize access="hasRole('${form_code}_${modify}')">
		        <span class="edit-button padding-right-5" data-ng-click="editPurchase(objItem.purchaseOrderNo,objItem.eStatus)" tooltip="Edit Row">
		         <i class="fa  fa-pencil text-success text"></i>
		        </span>
		   </security:authorize>
	       <security:authorize access="hasRole('${form_code}_${delete}')">
	        <span class="delete-button" ng-if="objItem.verifyFlag==null" data-ng-click="cancelPO(objItem.purchaseOrderNo,$index,objItem.eStatus)" title="Cancel PO">
	         <i class="fa fa-close text-danger-dker text"></i>
	        </span>
	        <span class="delete-button" ng-if="objItem.verifyRemarks!='BUNKER CANCELLED' && objItem.verifyFlag=='Y'" data-ng-click="cancelPO(objItem.purchaseOrderNo,$index,objItem.eStatus)" title="Cancel PO">
	         <i class="fa fa-close text-danger-dker text"></i>
	        </span>
	       </security:authorize>
       </td>
      </tr>
     
      <tr x-ng-show="showEmptyLabel">
       <td colspan="9">No Records Found</td>
      </tr>
      </tbody>
      </table>
   </div>
   <footer class="panel-footer">
    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
  </div>
 </div>
</div>

<script type="text/ng-template" id="CancelPO">
<div class="modal-header">Are you to Cancel Purchase Order? </div>
		<div class="modal-footer">
			<button class="btn btn-info" type="button" ng-click="yesCancelPo()">Yes</button>
			<button class="btn btn-danger" ng-click="noCancelPO()">No</button>
		</div>
 </script>