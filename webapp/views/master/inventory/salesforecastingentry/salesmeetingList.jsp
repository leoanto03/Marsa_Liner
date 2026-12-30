
<style>
.txtUpprCase {
	text-transform: uppercase;
}
</style>
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="breadcrumb-wrapper ng-scope">
	<div class="panel panel-default panel-default-form">
		<div class="panel panel-default panel-default-form ">
			<%@include file="/views/templates/panel-header-form.jsp"%>
		</div>
		<form class="form-horizontal" novalidate name="crmReportForm">

			<div class="panel-body">
				<div class="col-sm-12">
					<div class="col-sm-10">
						<div class="form-group">
							<label class="col-md-5 control-label" style="text-align: right;">Search
								Type</label>
								
								<div class="radio radio-inline">
								<label class="i-checks"> <input type="radio" class=""
									name="category1" value="Yearly Meeting Report" ng-model="serchBean.category1">
									<i></i> By Year
								</label>
							</div>
							<div class="radio radio-inline">
								<label class="i-checks"> <input type="radio" class=""
									name="category1" value="Quarterly Meeting Report" ng-model="serchBean.category1">
									<i></i> By Quarter
								</label>
							</div>
							<div class="radio radio-inline">
								<label class="i-checks"> <input type="radio" class=""
									name="category1" value="Monthly Meeting Report" ng-model="serchBean.category1">
									<i></i> By Month
								</label>
							</div>
								<div class="radio radio-inline">
								<label class="i-checks"> <input type="radio" class=""
									name="category1" value="Weekly Meeting Report" ng-model="serchBean.category1">
									<i></i> By Week
								</label>
							</div>
							<div class="radio radio-inline">
								<label class="i-checks"> <input type="radio" class=""
									name="category1" value="By Date Meeting Report" ng-model="serchBean.category1">
									<i></i> By Date
								</label>
							</div>
							
							<div class="radio radio-inline">
								<label class="i-checks"> <input type="radio" class=""
									name="category1" value="By Location Date Report" ng-model="serchBean.category1">
									<i></i> By Location & Date
								</label>
							</div>
							
						</div>
					</div>
				</div>
				<div></div>
				<br>

				<div class="row pl2pc pr10pc" style="padding-top: 3%;" ng-if="shwDate">
					<div class="col-md-4">
						<div class="form-group">
							<label class="col-md-5 control-label">From Date<span
								style="color: red;">*</span></label>
							<div class="col-md-7">
								<ng-bs3-datepicker data-ng-model="serchBean.fromDate"
									id="fromDate" name="fromDate" form-name="crmReportForm"
									friendly-name="From Date" validation="required" />
							</div>
						</div>
					</div>
					<div class="col-md-4">
						<div class="form-group">
							<label class="col-md-5 control-label">To Date<span
								style="color: red;">*</span></label>
							<div class="col-md-7">
								<ng-bs3-datepicker data-ng-model="serchBean.toDate" id="todate"
									name="toDate" form-name="crmReportForm" friendly-name="To Date"
									validation="required" />
							</div>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label class="col-md-5 control-label">Sales Person<span
								style="color: red;">*</span></label>
							<div class="col-md-7">
								<selectivity list="assignList" name="Sales Person"
									property="serchBean.assignedName" validation="required" 
									ng-model="serchBean.assignedName" friendly-name="Sales Person"
									form-name="crmReportForm"></selectivity>

							</div>
						</div>
					</div> 

					<!-- <div class="col-md-4">
						<div class="form-group">
							<label class="col-md-5 control-label">Customer</label>
							<div class="col-md-7">
								<input type="text" class="form-control input-sm" id="customer"
									name="Customer" ng-model="serchBean.customer"
									friendly-name="Customer" maxlength="50"
									form-name="crmReportForm" />
							</div>
						</div>
					</div> -->
				</div>
				
		<div class="row pl2pc pr10pc" style="padding-top: 3%;" ng-if="shwLocation">
					<div class="col-md-4">
						<div class="form-group">
							<label class="col-md-5 control-label">From Date<span
								style="color: red;">*</span></label>
							<div class="col-md-7">
								<ng-bs3-datepicker data-ng-model="serchBean.fromDate"
									id="fromDate" name="fromDate" form-name="crmReportForm"
									friendly-name="From Date" validation="required" />
							</div>
						</div>
					</div>
					<div class="col-md-4">
						<div class="form-group">
							<label class="col-md-5 control-label">To Date<span
								style="color: red;">*</span></label>
							<div class="col-md-7">
								<ng-bs3-datepicker data-ng-model="serchBean.toDate" id="todate"
									name="toDate" form-name="crmReportForm" friendly-name="To Date"
									validation="required" />
							</div>
						</div>
					</div>
					
					<div class="col-md-3">
						<div class="form-group">
							<label class="col-md-5 control-label">Country<span
								style="color: red;">*</span></label>
							<div class="col-md-7">
								<selectivity list="countryList" name="Country"
									property="serchBean.countryId" validation="required" 
									ng-model="serchBean.countryId" friendly-name="Country"
									form-name="crmReportForm"></selectivity>

							</div>
						</div>
					</div> 
				
				</div>
				
         <div class="row pl2pc pr10pc" style="padding-top: 3%;left:14%;"ng-if="shwYear">
					<div class="col-sm-12">
					<label class="col-md-5 control-label"
							style="text-align: right; margin-left: -8%;">Select Year
							 <span style="color: red;">*</span>
						</label>
						<div class="col-sm-3" style="margin-left: 0%">
							<selectivity list="yL" ng-model="serchBean.year" id="year"
							validation=required
								form-name="crmReportForm" property="serchBean.year" name="year"
								friendly-name="Year"></selectivity>
						</div>
						<div class="col-md-3">
						<div class="form-group">
							<label class="col-md-5 control-label">Sales Person <span style="color: red;">*</span></label>
							<div class="col-md-7">
								<selectivity list="assignList" name="Sales Person"
									property="serchBean.assignedName" validation="required"
									ng-model="serchBean.assignedName" friendly-name="Sales Person"
									form-name="crmReportForm"></selectivity>

							</div>
						</div>
					</div> 
						<!-- <div class="col-sm-4">
							<label class="col-md-5 control-label">Customer</label>
							<div class="col-md-7">
								<input type="text" class="form-control input-sm" id="customer"
									name="Customer" ng-model="serchBean.customer"
									friendly-name="Customer" maxlength="50"
									form-name="crmReportForm" />
							</div>
						</div> -->
				
					</div>
					</div>
				<div class="col-sm-12" ng-if="showperiod" style="padding-top: 3%;left:14%;">
					
					<div class="col-sm-5">
						<label class="col-md-5 control-label"
							style="text-align: right; margin-left: -8%;">Select Year
							- Month <span style="color: red;">*</span>
						</label>
						<div class="col-sm-3" style="margin-left: 0%">
							<selectivity list="yL" ng-model="serchBean.year" validation="required"
								form-name="crmReportForm" property="serchBean.year" name="Year"
								friendly-name="Year"></selectivity>
						</div>
						<div class="col-sm-1" style="width: 10px;">-</div>
						<div class="col-sm-3" ng-if="shwMonth">
							<selectivity list="monList" ng-model="serchBean.monItem"
								validation="required" form-name="crmReportForm"
								property="serchBean.monItem" name="Month List"
								friendly-name="Month"></selectivity>
						</div>



					<!-- 	<div class="col-sm-3" ng-if="shwQuarter">
							<selectivity list="qtrList" ng-model="serchBean.qtrItem"
								validation="required" form-name="crmReportForm" title={{title}}
								property="serchBean.qtrItem" name="Quarter"
								friendly-name="Quarter" ></selectivity>
						</div> -->


					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label class="col-md-5 control-label">Sales Person<span style="color: red;">*</span></label>
							<div class="col-md-7">
								<selectivity list="assignList" name="Sales Person"
									property="serchBean.assignedName" validation="required"
									ng-model="serchBean.assignedName" friendly-name="Sales Person"
									form-name="crmReportForm"></selectivity>

							</div>
						</div>
					</div> 

					<!-- <div class="col-md-3" style="margin-left: -7%;">
						<div class="form-group">
							<label class="col-md-5 control-label">Customer</label>
							<div class="col-md-7">
								<input type="text" class="form-control input-sm" id="customer"
									name="Customer" ng-model="serchBean.customer"
									friendly-name="Customer" maxlength="50"
									form-name="crmReportForm" />
							</div>
						</div>
					</div> -->
				</div>
				<div class="col-sm-12" ng-if="showqtr" style="padding-top: 3%;left:14%;">
					
					<div class="col-sm-5">
						<label class="col-md-5 control-label"
							style="text-align: right; margin-left: -8%;">Select Year
							- Quarter <span style="color: red;">*</span>
						</label>
						<div class="col-sm-3" style="margin-left: 0%">
							<selectivity list="yL" ng-model="serchBean.year" validation="required"
								form-name="crmReportForm" property="serchBean.year" name="Year"
								friendly-name="Year"></selectivity>
						</div>
						



					 	<div class="col-sm-4">
							<selectivity list="qtrList" ng-model="serchBean.qtrItem"
								validation="required" form-name="crmReportForm" title={{title}}
								property="serchBean.qtrItem" name="Quarter"
								friendly-name="Quarter" ></selectivity>
						</div> 


					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label class="col-md-5 control-label">Sales Person<span style="color: red;">*</span></label>
							<div class="col-md-7">
								<selectivity list="assignList" name="Sales Person"
									property="serchBean.assignedName" validation="required"
									ng-model="serchBean.assignedName" friendly-name="Sales Person"
									form-name="crmReportForm"></selectivity>

							</div>
						</div>
					</div> 

					<!-- <div class="col-md-3" style="margin-left: -7%;">
						<div class="form-group">
							<label class="col-md-5 control-label">Customer</label>
							<div class="col-md-7">
								<input type="text" class="form-control input-sm" id="customer"
									name="Customer" ng-model="serchBean.customer"
									friendly-name="Customer" maxlength="50"
									form-name="crmReportForm" />
							</div>
						</div>
					</div> -->
				</div>
				<div class="col-sm-12" ng-if="showeek" style="padding-top: 3%;left:14%;">
					
					<div class="col-sm-5">
						<label class="col-md-5 control-label"
							style="text-align: right; margin-left: -8%;">Select Year
							- Week <span style="color: red;">*</span>
						</label>
						<div class="col-sm-3" style="margin-left: 0%">
							<selectivity list="yL" ng-model="serchBean.year" validation="required"
								form-name="crmReportForm" property="serchBean.year" name="Year"
								friendly-name="Year"></selectivity>
						</div>
						



					 	<div class="col-sm-4">
							<selectivity list="weekList" ng-model="serchBean.weekList"
								validation="required" form-name="crmReportForm" title={{title}}
								property="serchBean.weekList" name="Week"
								friendly-name="Week" ></selectivity>
						</div> 


					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label class="col-md-5 control-label">Sales Person<span style="color: red;">*</span></label>
							<div class="col-md-7">
								<selectivity list="assignList" name="Sales Person"
									property="serchBean.assignedName" validation="required"
									ng-model="serchBean.assignedName" friendly-name="Sales Person"
									form-name="crmReportForm"></selectivity>

							</div>
						</div>
					</div> 

					<!-- <div class="col-md-3" style="margin-left: -7%;">
						<div class="form-group">
							<label class="col-md-5 control-label">Customer</label>
							<div class="col-md-7">
								<input type="text" class="form-control input-sm" id="customer"
									name="Customer" ng-model="serchBean.customer"
									friendly-name="Customer" maxlength="50"
									form-name="crmReportForm" />
							</div>
						</div>
					</div> -->
				</div>
				

				<div class="row col-sm-12"style="padding:43px">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="content">
							<div class="form-actions">
								<div class="row">
									<div class="col-md-12">
										<button class="btn btn-success"
											ng-click="getCRMSalesRpt(crmReportForm)" type="button">
											<i class="fa fa-search"></i> Search
										</button>

										<button class="btn btn-info" ng-click="reset()">
											<i class="fa fa-undo"></i> Reset
										</button>


										<button id="exportXl" class="btn btn-primary"
											data-ng-click="excel(serchBean);" type="button">
											<i class="fa fa-print"></i> Export Excel
										</button>

										<%-- <security:authorize access="hasRole('F5576_${print}')">
 --%>
										<button class="btn btn-success" 
											ng-click="print(serchBean)">
											<i class="fa fa-print"></i> Print PDF
										</button>
										<%-- 										</security:authorize>
 --%>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>




				<div class="col-md-12" style="margin-top: 23px;"
					ng-if="crmSalesRptList.length >0">
					<div class="panel panel-default">
						<div class="panel-body">
							<div class="panel panel-default panel-default-list"
								st-table="pendList" st-safe-src="crmSalesRptList">
								<div class="panel-body float-left padding-0"
									style="width: 100%;">
									<div class="table-responsive ">
										<table id="dt_basic"
											class="table table-striped table-bordered table-hover dataTable no-footer"
											role="grid" aria-describedby="dt_basic_info">
											<thead class="dataTables-Main-Head">
												<tr>
													<th class="width_9 subTable-brs sorting txtUpprCase"
														st-sort="followdate">Meeting Date</th>
													<th class=" subTable-brs sorting txtUpprCase"
														st-sort="customer">Customer</th>

													<th class=" subTable-brs sorting txtUpprCase"
														st-sort="srvcImprt">Contact Person</th>
													<th class=" subTable-brs sorting txtUpprCase"
														st-sort="divnCHA">Address</th>
													<!-- <th class=" subTable-brs sorting txtUpprCase"
														st-sort="description">Subject</th> -->
														
													<th class=" subTable-brs sorting txtUpprCase"
														st-sort="description">Discussion During Meeting</th>
													<th class=" subTable-brs sorting txtUpprCase"
														st-sort="remarks">Action Taken</th>
												</tr>
											</thead>
											<tbody class="dataTables-Main-Body">
												<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
													ng-repeat="prInv in pendList">
													<td class=" subTable-brs">{{prInv.visitDate}}</td>
													<td class=" subTable-brs ">{{prInv.customer}}</td>
													<td class=" subTable-brs ">{{prInv.contactPerson}}</td>

													<td class=" subTable-brs ">{{prInv.address}}</td>

													<!-- <td class=" subTable-brs ">{{prInv.subject}}</td> -->

													<td class=" subTable-brs ">{{prInv.description}}</td>
													<td class=" subTable-brs ">{{prInv.remarks}}</td>
												</tr>
											</tbody>
										</table>
									</div>
									<footer class="panel-footer panel-footer-list" style="padding:0px;">
										<%@include file="/views/templates/panel-footer-static.jsp"%>
									</footer>
								</div>
							</div>
						</div>

					</div>
				</div>




			</div>

		</form>

	</div>
</div>