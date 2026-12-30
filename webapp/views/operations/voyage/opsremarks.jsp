<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="bg-light lter b-b wrapper-md">
	<div class="row">
		<div class="col-sm-12 col-xs-12 col-md-12">
			<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
			<!-- <ol class="breadcrumb padding-left-0">
				<li><a> Operations </a></li>
				<li><a>Voyage</a></li>
				<li><a>Actual Voyage</a></li>
			</ol> -->
		</div>
	</div>
	</div>
</div>
<div class="wrapper-md">
	<div class="panel panel-default">
		<div class="panel-heading font-bold">OPS Remarks</div>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body form-horizontal">
			<div class="row book-widget-row">
				<div class="col-sm-12 col-md-4 col-lg-4">
					<fieldset>
						<div class="form-group">
							<label class="col-md-5 control-label">Vessel</label>
							<div class="col-md-7">
		  						<selectivity list="vesselist" property="voyageHeader.vessel" id="vessel"></selectivity>
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-5 control-label">From Date</label>
							<div class="col-md-7">
								   <ng-bs3-datepicker data-ng-model="voyageHeader.actualStartDate" date-format="DD/MM/YYYY" id="sch_start_date" />
							</div>
						</div>
						
					</fieldset>
				</div>
				
				<div class="col-sm-12 col-md-4 col-lg-4">
					<fieldset>
					<div class="form-group">
						<label class="col-md-5 control-label">Voyage</label>
						<div class="col-md-7">
							<selectivity list="voyageList" property="voyageHeader.voyageId" id="voyage_id"></selectivity>
						</div>
					</div>
						
					<div class="form-group">
						<label class="col-md-5 control-label">To Date</label>
						<div class="col-md-7">
							<ng-bs3-datepicker data-ng-model="voyageHeader.actualEndDate" date-format="DD/MM/YYYY" id="sch_start_date"  />
						</div>
					</div>
						
						
					</fieldset>
				</div>
				<div class="col-sm-12 col-md-4 col-lg-4">
					<fieldset>
					<div class="form-group">
							<label class="col-md-5 control-label">Service</label>
							<div class="col-md-7">
							<selectivity list="serviceList" property="voyageHeader.service" id="service"></selectivity>
							<!-- 	<label class="control-label">{{voyageHeader.service}}</label> -->
							</div>
						</div>
						<div class="form-group">	
						<label class="col-md-5 control-label">Arrival Date</label>	
						<div class="col-md-7">	
							<ng-bs3-datepicker data-ng-model="voyageHeader.arrivalDate" date-format="DD/MM/YYYY HH:mm" id="arrivalDate"  />	
						</div>	
					</div>						
					</fieldset>
				</div>
				
				

			</div>
			<!-- <div class="col-sm-12 col-md-4 col-lg-4">
					<fieldset>
						<div class="form-group">
									<label class="col-md-5 control-label">Service</label>
									<div class="col-md-7">
										<label class="control-label">{{voyageHeader.service}}</label>
									</div>
								</div>
					</fieldset>
				</div> -->

								
			<div align="center">
				<div class="row panel-body">
					<div class="col-md-12 ">
					<security:authorize access="hasRole('${form_code}_${search}')">
						<button class="btn btn-success" type="button"
							data-ng-click="searchActualVoyage();">
							<i class="fa fa-search"></i> Search
						</button>
						</security:authorize>
						
						
						<div class="btn btn-primary"  ng-click="exportData()">
       						<span class="fa fa-file-excel-o"> OPS Remarks Report</span>
      					 <a id="exportXl" style="display:none"
							href="filePath/OPS_Remarks.xlsx" download="OPS_Remarks.xlsx"></a>
      						</div>
      						
      					
      					<div class="btn btn-primary"  ng-click="exportData1()">
       						<span class="fa fa-file-excel-o"> Sector based Actual Window Report</span>
      					 <a id="exportXl1" style="display:none"
							href="filePath/Actual_Window_Report.xlsx" download="Actual_Window_Report.xlsx"></a>
      						</div>
      						
      						
						<!-- <button id="exportXl" type="submit" class="btn btn-primary" style="display:none"
						 ng-click="exportData()" href="filePath/DailyOperatingLinerP&LReport.xlsx" 
						download="DailyOperatingLinerP&LReport.xlsx">Export To Excel</button> -->
						
					</div>
				</div>
			</div>
		</div>
	</div>
	
	
	
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<div
			class="panel-heading panel-heading-list padding-right-0 padding-left-0 float-left font-bold">
			 <%@include file="/views/layout/panel-header-no-breadcrumb.jsp"%>
		</div>
		 <div class="panel-body float-left padding-0">
			<div class="table-responsive">
       			<table class="table table-striped table-hover dataTable no-footer"  >
     				<thead class="dataTables-Main-Head">
   		  				<tr>
							<th class="width_3 sorting text-center" st-sort="departureId">Vessel</th>
							<th class="width_3 sorting text-center" st-sort="departureId">Voyage</th>
							<th class="width_3 sorting text-center" st-sort="vesselName1">Schedule Start Date</th>
							<th class="width_3 sorting text-center" st-sort="voyageId1">Schedule End Date</th>
							<th class="width_3 sorting text-center" st-sort="portCode">Service</th>
							<th class="width_3 sorting text-center" st-sort="portCode">Status</th>
							<th class="width_3 text-center">Action</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="actualVoyage in displayedCollection">
							<td class="text-center">{{actualVoyage.vesselName}}</td>
							<td class="text-center">{{actualVoyage.voyageId}}</td>
							<td class="text-center">{{actualVoyage.actualStartDate}}</td>
							<td class="text-center">{{actualVoyage.actualEndDate}}</td>
							<td class="text-center">{{actualVoyage.sectorName}}</td>
							<td class="text-center">{{actualVoyage.status}}</td>
							<td class="td-actions text-center">
							<security:authorize access="hasRole('${form_code}_${view}')">
							<span> <i
									class="fa   fa-eye text-success text"
									data-ng-click="viewVoyage(actualVoyage)"></i>
							</span> </security:authorize></td>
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
