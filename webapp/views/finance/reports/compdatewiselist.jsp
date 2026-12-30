<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
			<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
	       <form class="form-horizontal" name="storageInvoiceReportForm">
		        <div class="row">
		    	   <div class="col-sm-12 col-md-12 col-lg-12">
			        	 <!-- <div class="col-sm-6 col-md-6 col-lg-6">
							<fieldset>
								<div class="form-group">
       <label class="col-md-4 control-label">Invoice Type<span style="color: red;">*</span></label>
           <selectivity list="salesTypeList" ng-model="invoiceDraft.invoiceType" property="invoiceDraft.invoiceType" name="invoiceType"
         friendly-name="Invoice Type"></selectivity> 
         </div>
       <div class="form-group">
       <label class="col-md-4 control-label"> Company
			           <span style="color: red;">*</span>
			          </label>
       <div class="col-md-8">
			           <selectivity list="companyList" ng-model="storageInvoiceReportBean.company" property="storageInvoiceReportBean.company"
			           id="company_id" object="company" name="company_id"
			           validation="required" friendly-name="Company" form-name = "storageInvoiceReportForm"></selectivity>
			          </div>
			          </div>
      </div>
							</fieldset>
						</div> -->
							<div class="col-sm-6 col-md-6 col-lg-6">
							<fieldset>
							<div class="form-group">
      <label class="control-label col-md-5"> Company
			           <span style="color: red;">*</span>
			          </label>
			          <div class="col-md-7" >
           <selectivity list="companyList" ng-model="companydatewiseReportBean.company" property="companydatewiseReportBean.company"
			           id="company_id" object="company" name="company_id"
			           validation="required" friendly-name="Company" form-name = "storageInvoiceReportForm"></selectivity>
			              </div>
         </div>
							<div class="form-group">
       <label class="control-label col-md-5">Voucher Type<span style="color: red;">*</span></label>
       <div class="col-md-7" >
           <selectivity list="salesTypeList" ng-model="companydatewiseReportBean.invoiceType" property="companydatewiseReportBean.invoiceType" name="invoiceType"
         friendly-name="Invoice Type"></selectivity> 
         </div>
         </div>
								
							</fieldset>
						</div>
						<div class="col-sm-6 col-md-6 col-lg-6">
							<fieldset>
							
							<div class="form-group">
						          <label for="inputPassword" class="control-label col-md-5">From Date
						          <span style="color: red;">*</span></label>
						          <div class="col-md-7">
						          	<div class="input-group input-append date" id="tdr_fromDate">
						          		<input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy"
						          									ng-model="companydatewiseReportBean.fromDate" name="fromDate" id="fromDate">
									 	<span class="input-group-addon add-on">
						     				<span class="glyphicon glyphicon-calendar"></span>
										</span>
						  			  </div>
						  			  </div>
						        </div>
								<div class="form-group">
						          <label for="inputPassword" class="control-label col-md-5">To Date
						          <span style="color: red;">*</span></label>
						          <div class="col-md-7">
						               <div class="input-group input-append date" id="tdr_toDate">
						          		<input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy"
						          									ng-model="companydatewiseReportBean.toDate" name="toDate" id="toDate">
									 	<span class="input-group-addon add-on">
						     				<span class="glyphicon glyphicon-calendar"></span>
										</span>
						  			  </div>
						          </div>
						        </div>
							</fieldset>
						</div>
					</div>				
	        	</div>
		        <div class="form-actions">
		         <div class="row">
		          <div class="col-md-12 ">
		           <!-- 	<button class="btn btn-success" ng-click="viewReport()">
		            	<i class="fa fa-search"></i>View
		           	</button> -->
		           	<button class="btn btn-primary" ng-click="exportcompdateinvoicereport(companydatewiseReportBean)">
		            	<i class="fa fa-search"></i>Export Excel
		           	</button>
		           		<button class="btn btn-info" type="reset" class="btn btn-success"
							ng-click="formreset()">
							<i class="fa fa-undo"> </i>Reset
						</button>	
		           	<a id="excelExportCompdate" style="display:none" ng-href={{companydatewiseReportBean.filePath}} download={{companydatewiseReportBean.fileName}}></a>				
		           	<!--  <button class="btn btn-info" type="reset" class="btn btn-success">
		            <i class="fa fa-undo"></i>Reset
		           </button> -->
		          </div>
		         </div>
		        </div>
		       <%-- <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="searchList">
  <%@include file="/views/layout/panel-header.jsp"%>
	<div class="panel-body padding-0">
   <div class="table-responsive ">
    <table class="table table-striped table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
                                            
         	                                <th class="width_1 text-center">Mlo</th>
											<th class="width_7 text-center">Container no</th>
											<th class="width_7 text-center">Line Code</th>
											<th class="width_15 text-center">Container Type</th>
											<th class="width_7 text-center">Rotation</th>
											<th class="width_7 text-center">Date Difference</th>
											<th class="width_7 text-center">Count of Provision Dates</th>
											<th class="width_7 text-center">Provision</th>
											<th class="width_7 text-center">Discharge Date</th>
											<th class="width_7 text-center">Loading Date</th>
											<th class="width_7 text-center">D20</th>
											<th class="width_7 text-center">D40</th>
											<th class="width_7 text-center">D45</th>
											<th class="width_7 text-center">M20</th>
											<th class="width_7 text-center">M40</th>
											<th class="width_7 text-center">M45</th>
											<th class="width_7 text-center">Days per Container</th>
											<th class="width_7 text-center">Weight</th>
											<th class="width_7 text-center">Shipment Term</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objItem in displayedCollection">
                                            
											<td >{{objItem.mlo}}</td>
											<td >{{objItem.conNo}}</td>
											<td >{{objItem.lCode}}</td>
											<td >{{objItem.conType}}</td>
											<td >{{objItem.rotation}}</td>
											<td >{{objItem.diff}}</td>
											<td >{{objItem.prodt}}</td>
											<td >{{objItem.provision}}</td>
											<td >{{objItem.dDate}}</td>
											<td >{{objItem.lDate}}</td>
											<td >{{objItem.d20}}</td>
											<td >{{objItem.d40}}</td>
											<td >{{objItem.d45}}</td>
											<td >{{objItem.m20}}</td>
											<td >{{objItem.m40}}</td>
											<td >{{objItem.m45}}</td>
											<td >{{objItem.days}}</td>
											<td >{{objItem.weight}}</td>
											<td >{{objItem.sTerm}}</td>        
      </tr>
      <tr x-ng-show="showEmptyLabel">
       <td colspan="6" class="text-center">No Records Found</td>
      </tr>
     </tbody>
    </table>
   </div>
   <footer class="panel-footer">
    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
  </div>
</div> --%>
	    	</form>
	    </div> <!-- /panel-body -->
	</div> <!-- /panel-default -->
   </div> <!-- /wrapper-md -->
   

