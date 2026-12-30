<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<head>
<META HTTP-EQUIV="Pragma" CONTENT="no-cache">
<META HTTP-EQUIV="Expires" CONTENT="-1">
</head>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
				<%@include file="/views/layout/panel-header-form.jsp"%>
			</div>
		<div class="panel panel-default">
			<form name="userLogForm" method="post" class="form-horizontal"
				novalidate>			
				<!-- <div class="col-sm-12 col-md-6 col-lg-4">
    <fieldset>
        <div class="form-group form-group-label-left">
            <label class="col-md-3 col-md-offset-1 control-label">Vessel</label>
            <div class="col-md-7">
                <selectivity list="vesselList" property="userLog.vesselCode" 
                             name="vessel" id="vessel" 
                             object="userLog.vesselCode"
                             friendly-name="Vessel">
                </selectivity> 
            </div>
        </div>
        
        <div class="form-group form-group-label-left">
            <label class="col-md-3 col-md-offset-1 control-label">Voyage</label>
            <div class="col-md-7">
                <div id="voyage_select" class="selectivity-input example-input selectivity-slot voyage_sel">
                    <selectivity list="voyageList" property="userLog.voyageId" 
                                 name="voyage" id="voyage"
                                 object="userLog.voyageId"
                                 friendly-name="Voyage">
                    </selectivity>
                </div>
            </div>
        </div>
    </fieldset>
</div>
				
				<div class="form-actions text-center">
					<div class="row ">
						<div class="col-md-offset-5 col-md-2">
							<button class="btn btn-success" type="button"
								ng-click="getUserLogList()">
								<i class="fa fa-search"></i> Search
							</button>
							<button class="btn btn-primary" type="button" id="exportXlReport"
								ng-click="excelReport()">Export Excel</button>
						</div>
					</div>
				</div> -->
				
	<br>			
				<!-- Vessel & Voyage Row -->
<div class="row">

    <!-- Vessel -->
    <div class="col-md-4">

        <div class="form-group">

            <label class="col-md-3 control-label">
                Vessel
            </label>

            <div class="col-md-6">

                <selectivity
                        list="vesselList"
                        property="userLog.vesselCode"
                        object="userLog.vesselCode"
                        name="vessel"
                        id="vessel"
                        friendly-name="Vessel">
                </selectivity>

            </div>

        </div>

    </div>


    <!-- Voyage -->
    <div class="col-md-4">

        <div class="form-group">

            <label class="col-md-3 control-label">
                Voyage
            </label>

            <div class="col-md-6">

                <selectivity
                        list="voyageList"
                        property="userLog.voyageId"
                        object="userLog.voyageId"
                        name="voyage"
                        id="voyage"
                        friendly-name="Voyage">
                </selectivity>

            </div>

        </div>

    </div>

</div>


<!-- Search Button Row -->
<div class="row m-t-md">

    <div class="col-md-4 col-md-offset-2 text-center">

        <button type="button"
                class="btn btn-success"
                ng-click="getUserLogList()">

            <i class="fa fa-search"></i>
            Search

        </button>

    </div>

</div>

				<%-- <div class="panel panel-default panel-default-list"
					st-table="displayedCollection" st-safe-src="rowCollection">
					<div class="panel-heading panel-heading-list  font-bold">
						<%@include file="/views/layout/panel-header.jsp"%>
					</div>
					<div class="panel-body float-left padding-0" style="width: 100%">
						<div class="table-responsive ">
							<table
								class="table table-striped b-t b-light table-hover dataTable no-footer"
								style="border: 0px solid Red">
								<thead class="dataTables-Main-Head">
									<tr>
										<th class="sorting width_10" st-sort="employeeId">Employee</th>
										<th class="sorting width_15" st-sort="formId">Form Name</th>
										<th class="sorting width_10" st-sort="action">Action</th>
										<th class="sorting width_10" st-sort="action">Identifier</th>
										<th class="sorting width_35" st-sort="fieldName">Description</th>
										<th class="sorting width_10" st-sort="createdOn">Date
											Time</th>
										<th class="sorting width_10" st-sort="createdOn">IP</th>
									</tr>
								</thead>
								<tbody class="dataTables-Main-Body">
									<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
										ng-repeat="userLogItem in displayedCollection">
									<!-- 	<td>{{userLogItem.employeeId}} -
											{{userLogItem.employeeName}}</td> -->
											<td>{{userLogItem.employeeId}}</td>
										<!-- <td>{{userLogItem.formCode}} - {{userLogItem.formName}}</td> -->
										<td>{{userLogItem.formCode}} </td>
										<td>{{userLogItem.actionType}}</td>
										<td>{{userLogItem.primaryDataId}}</td>
										<td>{{userLogItem.logDescription}}</td>
										<td>{{userLogItem.logdate}}</td>
										<td>{{userLogItem.ipAddres}}</td>
									</tr>
								</tbody>
							</table>
						</div>
						<footer class="panel-footer panel-footer-list">
							<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
						</footer>
						<!-- /panel-body -->						
					</div>					
				</div> --%>
				
									
									<br>
					<div class="row">
					    <div class="col-xs-12">
					        <div id="jqgrid">
					            <table id="userLogGrid"></table>
					            <div id="userLogPager"></div>
					        </div>
					    </div>
					</div>
				
				
			</form>
		</div>
		<!-- Panel Body close -->
	</div>
	<!-- wrapper-md -->
<!-- </div> -->

