<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		   <input type="hidden" value="${form_code}" id="form_code_id">
		   <div class="panel-body">
			<form class="form-horizontal" name="spcaErrorReportForm" novalidate>
				<div class="row">
					<div class="col-sm-10 col-md-5 col-lg-5">
						<fieldset>
							<div class="form-group">
								<label class="col-md-4 control-label">Active Vessel <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-7">
									<selectivity list="vesselList" property="spcaErrorReport.vesselCode"
										id="vesselCode"></selectivity>
								</div>
							</div>

						</fieldset>
					</div>
					
					<div class="col-sm-10 col-md-5 col-lg-5">
						<fieldset>

							<div class="form-group">
								<label class="col-md-4 control-label">Voyage <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-7">
									<selectivity list="voyageList" property="spcaErrorReport.voyageNo"
										id="voyageNo"></selectivity>
								</div>
							</div>

						</fieldset>
					</div>
				</div>

				<br>
				<div class="form-actions">
					<div class="row" id="btnRowDivId">

						<div class="col-md-12">

							<%-- <security:authorize access="hasRole('${form_code}_${add}')"> --%>

								<%-- <button class="btn btn-success" type="submit" tooltip="Add"
									ng-click="addArrData()">
									<i class="fa fa-add"></i> ADD Arr
								</button>
									</security:authorize>
								<button class="btn btn-success" type="submit" tooltip="Add"
									ng-click="addDeptData()">
									<i class="fa fa-add"></i> ADD Dept
								</button> --%>
								
						
<%-- 							<security:authorize access="hasRole('${form_code}_${search}')">
 --%>								<button class="btn btn-success" type="submit" tooltip="Search"
									ng-click="onSearch(spcaErrorReportForm)">
									<i class="fa fa-search"></i> Search
								</button>
<%-- 							</security:authorize>
 --%>
<%-- 							<security:authorize access="hasRole('${form_code}_${export}')">
 --%>								<!-- <button class="btn btn-primary" type="button"
									ng-click="exportSpca(spcaErrorReport)">
									<i class="fa fa-download"></i> Export
								</button> -->
						<%-- 	</security:authorize> --%>
                               <!-- <button class="btn btn-danger " ng-click="reset();" type="reset">
								<i class="fa fa-undo"></i> Reset
							</button> -->
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>
<div class="wrapper-md" data-ng-if="rowCollection.length !== 0">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb padding-left-0">
				<li><a>SPCA Error Report</a></li>
			</ol>
		</div>
		<div class="panel-body " st-table="displayedCollection"
			st-safe-src="rowCollection">
			<div class="widget-body no-padding ">
				<div class="table-responsive ">
					<table
						class="table table-striped b-t b-light table-hover dataTable no-footer">
						<thead class="dataTables-Main-Head">
							<tr>
							<th class="width_12">Report Type</th>
							<th class="width_12">Date/Time</th>
								<th class="width_12">Vessel</th>
								<th class="width_12">Voyage</th>
							    
								<th class="width_12">Error Message</th>
								<th class="width_12">Subject</th>
								<th class="width_12">Action</th>
							</tr>
						</thead>
						<tbody data-ng-repeat="objSpcaErrorReport in displayedCollection ">
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'">
							    <td data-ng-bind="objSpcaErrorReport.reportType"></td> 	
							    <td data-ng-bind="objSpcaErrorReport.eospDeptDatetime"></td>							
							    <td data-ng-bind="objSpcaErrorReport.vessel"></td>
								<td data-ng-bind="objSpcaErrorReport.voyageNo"></td>
							    
								<td data-ng-bind="objSpcaErrorReport.errorMsg"></td>
								<td data-ng-bind="objSpcaErrorReport.subject"></td>
								<td class="td-actions text-center"><%-- <security:authorize
										access="hasRole('${form_code}_${modify}')"> --%>
										<span> <i class="fa  fa-pencil text-success text"
											data-ng-click="editRowBtn(objSpcaErrorReport)"></i>
										</span>
<%-- 									</security:authorize> <security:authorize access="hasRole('${form_code}_${delete}')">
 --%>										<!-- <span> <i class="fa fa-trash-o text-danger-dker text"
											data-ng-click="deleteRow(objSpcaErrorReport.reportType)"
											></i>
										</span> -->
<%-- 									</security:authorize></td>
 --%>							</tr>
						</tbody>
					</table>
				</div>
				<footer class="panel-footer">
					<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
				</footer>
			</div>
		</div>
	</div>

</div>
