<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
	       <form class="form-horizontal" name="profitLossSearchForm">
		        <div class="row">
		    	   <div class="col-sm-12 col-md-12 col-lg-12">			         	
			        	 <div class="col-sm-4 col-md-4 col-lg-4">
							<fieldset>
								<div class="form-group">
										<label for="inputPassword" class="control-label col-md-5">From Date
										<span style="color: red;">*</span></label>
										<div class="col-md-7">
												<div class="input-group input-append date" id="su_fromDate">
			   									<input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy"
			   									ng-model="surveyorData.fromDate" name="fromDate" id="fromDate">
												 <span class="input-group-addon add-on">
			           								<span class="glyphicon glyphicon-calendar"></span>
			       								 </span>
							     				</div>
										</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-4 col-md-4 col-lg-4">
							<fieldset>
								<div class="form-group">
										<label for="inputPassword" class="control-label col-md-5">To Date
										<span style="color: red;"></span></label>
										<div class="col-md-7">
												<div class="input-group input-append date" id="su_toDate">
			   									<input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy"
			   									ng-model="surveyorData.toDate" name="toDate" id="toDate">
												 <span class="input-group-addon add-on">
			           								<span class="glyphicon glyphicon-calendar"></span>
			       								 </span>
							     			</div>
										</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-4 col-md-4 col-lg-4">
							<fieldset>
								<div class="form-group">
									<label class="col-md-5 control-label"> Surveyor
										<span style="color: red;"></span>
									</label>
									<div class="col-md-7">
										<selectivity list="surveyorList" property="surveyorData.surveyor" id="surveyor" object="surveyor"></selectivity>
									</div>
								</div>
							</fieldset>
						</div>
					</div>				
	        	</div>
	        	<a id="PLExport" stype="display:none"
						href="filePath/ProfitAndLoss.xls"
						download="ProfitAndLoss.xls"></a>
		        <div class="form-actions">
		         <div class="row">
		          <div class="col-md-12 ">
		           <security:authorize access="hasRole('${form_code}_${view}')">
		           <button class="btn btn-success" ng-click="viewProfitLoss()">
		            <i class="fa fa-search"></i>View Report
		           </button>
		            		     </security:authorize>     
		          </div>
		         </div>
		        </div>
		        
		        <div class="table-responsive col-sm-12 col-md-12 col-lg-12 m-t-sm"
					data-st-table="displayedCollection" data-st-safe-src="rowCollection">
					<h3>Bunker Surveyor Report</h3>
					<table
						class="table table-striped b-t b-light table-hover dataTable no-footer">
						<thead class="dataTables-Main-Head">
							<tr>
								<th class="sorting width_6" data-st-sort="bunkerRefNo">Bunker Ref No</th>
								<th class="sorting width_6" data-st-sort="manageName">Manage Name</th>
								<th class="sorting width_4" data-st-sort="port">Port</th>
								<th class="sorting width_6" data-st-sort="purchaseOrderNo">Purchase Order No</th>
								<th class="sorting width_5" data-st-sort="requestNo">Request No</th>
								<th class="sorting width_6" data-st-sort="supplierCode">Supplier Code</th>
								<th class="sorting width_6" data-st-sort="supplierDate">Supplier Date</th>
								<th class="sorting width_6" data-st-sort="supplierName">Supplier Name</th>
								<th class="sorting width_6" data-st-sort="supplyDate">Supply Date</th>
								<th class="sorting width_4" data-st-sort="vesselId">Vessel</th>
								<th class="sorting width_4" data-st-sort="voyage">Voyage</th>
							</tr>
						</thead>
						<tbody>
							<tr data-ng-repeat="reportObj in displayedCollection">
								
								<td>{{reportObj.bunkerRefNo}}</td>
								<td>{{reportObj.manageName}}</td>
								<td>{{reportObj.port}}</td>
								<td>{{reportObj.purchaseOrderNo}}</td>
								<td>{{reportObj.requestNo}}</td>
								<td>{{reportObj.supplierCode}}</td>
								<td>{{reportObj.supplierDate}}</td>
								<td>{{reportObj.supplierName}}</td>
								<td>{{reportObj.supplyDate}}</td>
								<td>{{reportObj.vesselId}}</td>
								<td>{{reportObj.voyage}}</td>
							</tr>
						</tbody>
					</table>

					<footer class="panel-footer">
						 <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
					</footer>
				</div>
		        
		        
		        
		       <!-- <div class="row">
		       		<div class="col-sm-12 col-md-12 col-lg-12 padding-top-10" id="jqgrid">
						<table id="plReportGrid"></table>
						<div id="plReportGridPage"></div>
					</div>	
		       </div> -->
	    	</form>
	    </div> <!-- /panel-body -->
	</div> <!-- /panel-default -->
   </div> <!-- /wrapper-md -->
   


