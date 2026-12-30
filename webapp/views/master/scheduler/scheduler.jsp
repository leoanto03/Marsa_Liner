<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<div
			class="panel-heading panel-heading-list padding-right-0 padding-left-0 float-left font-bold">
			<div
				class="col-sm-3 col-md-7 padding-right-0 padding-left-0 header-with-breadcrumb">
				<ol class="breadcrumb inline-block padding-left-0">
					<!--      <li><a>Master</a></li> -->
					<li><a x-ui-sref="app.master.scheduler.scheduler">Scheduler
							List</a></li>
				</ol>
			</div>
			<button class="btn btn-danger"
									data-ng-click="trigger()" type="button">
									<i class="fa fa-bolt"></i>ProformaInvoiceTrg
								</button>
			<div class="col-sm-3 col-md-2 padding-right-0 padding-left-0">
				<div class="input-group">
					<span class="input-group-btn">
						<button class="glyphicon glyphicon-search btn btn-sm btn-default"
							type="button"></button>
					</span> <input type="text" st-search=""
						class="input-sm form-control table-search-filter"
						placeholder="Search">
				</div>
			</div>
		</div>
		<div class="panel-body no-padding">
			<div
				class="dataTables_wrapper form-inline dt-bootstrap no-footer ui-jqgrid ui-corner-all"
				st-table="displayedCollection" st-safe-src="rowCollection">
				<table id="dt_basic"
					class="table table-striped table-bordered table-hover dataTable no-footer"
					width="100%" role="grid" aria-describedby="dt_basic_info"
					style="width: 100%;">
					<thead>
						<tr>
							<th class="width_1"><label class="i-checks m-b-none">
									<input type="checkbox" name="post[]"> <i></i>
							</label></th>
							<th class="sorting width_20" st-sort="schedId">Scheduler Id</th>
							<th class="sorting width_30" st-sort="taskName">Task Name</th>
							<th class="sorting width_30" st-sort="nextRunTime">Next Run
								Time</th>
							<th class="sorting width_30" st-sort="lastRunTime">Last Run
								Time</th>
							<th class="sorting width_30" st-sort="status">Status${form_code}_${add}</th>
							<th class="sorting width_30" st-sort="pfstatus">Pass/Fail</th>
							<th class='sorting width_30' st-sort ="schedulerOnOff">ON/OFF</th>
							<th class='sorting width_30' st-sort ='posting'>Posting<th>
							
<%-- 							<security:authorize access="hasRole('${form_code}_${add}')"> --%>
							<th class="text-center">Action</th>
<%-- 							</security:authorize> --%>
						</tr>
					</thead>
					<tbody ng-repeat="objSchedulerItem in displayedCollection">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'">
							<td class="width_1"><label class="i-checks m-b-none">
									<input type="checkbox" name="post[]"> <i></i>
							</label></td>
							<td>{{objSchedulerItem.schedId}}</td>
							<td>{{objSchedulerItem.taskName}}</td>
							<td>{{objSchedulerItem.nextRunTime}}</td>
							<td>{{objSchedulerItem.lastRunTime}}</td>
							<td>{{objSchedulerItem.status}}</td>
							<td>{{objSchedulerItem.pfstatus}}</td>
							<td>{{objSchedulerItem.schedulerOnOff == true ? 'ON' : 'OFF'}}</td> 
							<td>{{objSchedulerItem.posting == true ? 'ON' : 'OFF'}}</td>
<%-- 							<security:authorize access="hasRole('${form_code}_${add}')"> --%>
							<td><a ng-click="execute(objSchedulerItem)"> <span
									class="tool-tip-span font-blue"><font color="blue">Execute
											Now</font></span></a></td>
							<td class=" td-actions text-center"><span> <i
									class="fa  fa-pencil text-success text"
									data-ng-click="editRow(objSchedulerItem,$index)"></i>
							</span></td>
							<%-- 										</security:authorize> --%>
<!-- 							<td class=" td-actions text-center"><span> <i -->
<!-- 									class="fa  fa-pencil text-success text" -->
<!-- 									data-ng-click="editRow(objSchedulerItem,$index)"></i> -->
<!-- 							</span> <span> <i class="fa fa-trash-o text-danger-dker text" -->
<!-- 									data-ng-click="deleteRow(objSchedulerItem.schedId,$index)"></i> -->
<!-- 							</span></td> -->
						</tr>
					</tbody>
				</table>
			</div>
			<footer class="panel-footer panel-footer-list">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
		</div>
		<!-- end widget content -->
	</div>
</div>