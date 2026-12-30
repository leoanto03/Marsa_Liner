<style>
.custom-col-md-6 {
	padding-right: 0px;
	padding-left: 0px;
}

.custom-col-md-3 {
	padding-right: 25px;
}

 table.dataTable thead .sorting:after { 
   content: ""; 
 } 
 select{ 
 -webkit-appearance: none; 
   padding: 0; 
  text-indent: 8px; 
   padding : 0 !important; 
 } 
 .input-group-addon{ 
 display:none !important; 
 }
 .form-control[disabled], .form-control[readonly], fieldset[disabled] .form-control { 
  background-color:white !important; 
  border:0px !important; 
 } 
 .b-grey{ 
 border:0px !important;
}
.form-label-control{
line-height: 35px;
}
</style>

<div class="wrapper-md"  style="overflow-y: auto;">
<!-- 	<div class="panel panel-default panel-default-form">
 -->		
<%--  <%@include file="/views/layout/panel-header-form.jsp"%>
 --%>		<div class="panel-body">
			<form name="generalInvoiceForm" class="form-horizontal" novalidate>
				
	<div class="row" st-table="displayedCollection"
							st-safe-src="fulllist">
							<div
								class="table-responsive col-sm-12 col-md-12 col-lg-12 m-t-sm">
								<fieldset class="width_100">
									<table
										class="table table-striped b-t b-light table-hover dataTable no-footer">
										<thead class="dataTables-Main-Head">
											<tr>
												<th class="width_10 text-center">Cust Code</th>
												<th class="width_25 text-center">Cust Name</th>
												<th class="width_30 text-center">Remarks</th>
												
											</tr>
											
										</thead>
										<tbody>
											<tr data-ng-repeat="reportObj in displayedCollection">

												<td st-search="mlocode" class="width_10 text-left"><span
													ng-bind="reportObj.payerCode"></span></td>
												<td class="width_20 padding-number-align text-left"><span
													ng-bind="reportObj.payerName"></span></td>
												
                                                    <td class="width_100 padding-number-align text-center">
                                                    
			        <textarea id="txtNarration" ng-model="reportObj.remarks" name="Narration"
			        class="custom-scroll width_100" rows="2"></textarea>
													</td>
											</tr>
										</tbody>
									</table>
								</fieldset>
							</div>
							
					</form>
				<div class="row">
						<div class="col-sm-12 col-md-12 col-lg-12">
							<div class="content">
								<div class="form-actions">
									<div class="row">
										<div class="col-md-12">
										<!-- 	<button ng-model="add" class="btn btn-success" ng-if="!edit"
												class="btn btn-success"
												data-ng-click="savePIN(purchaseInvoiceData)">
												<i class="fa fa-save"></i> Save
											</button> -->
											
<button ng-model="add" class="btn btn-success ng-scope" type="button" class="btn btn-success" 
	           	        		ng-click="saveRemarkvalue(fulllist)">
	        		<i class="fa fa-save"></i>
	        		Save
	       		</button>
        <button class="btn btn-danger" type="reset" class="btn btn-success" ng-click="closeThisDialog('button')">
       <i class="fa fa-close"></i>
      Cancel
      </button>
											
										</div>
									</div>
								</div>
								<!-- /form-actions -->
							</div>
						</div>
					</div>
		</div>
<!-- 	</div>
 --></div>
