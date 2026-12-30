<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>

<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<%@include file="/views/layout/panel-header.jsp"%>
		<div class="row text-center">
     <div class="row">
      <div class="col-md-5">  
      </div>
      <div class="col-md-6">  
      <div class="row book-widget-row">
<div class="col-sm-12 col-md-6 col-lg-6">
      <fieldset>
  <div class="form-group">
        <label class="col-md-5 control-label" style="margin-top: 5px;">Valid From</label>
        <div class="col-md-6 inputGroupContainer">
         <div class="input-group input-append date" id="validFromDate">
          <input type="text" class="form-control input-sm" name="offHireDate" id="offHireDate" ng-model="searchObject.offHireDate" placeholder='dd/mm/yyyy' nextvalue="onHireDate"/>
          <span class="input-group-addon add-on">
           <span class="glyphicon glyphicon-calendar"></span>
          </span>
         </div>
        </div>
       </div>
      </fieldset>
 </div> 
 <div class="col-sm-12 col-md-6 col-lg-6">
      <fieldset>
  <div class="form-group">
        <label class="col-md-5 control-label" style="margin-top: 5px;">Valid To</label>
        <div class="col-md-6 inputGroupContainer">
         <div class="input-group input-append date" id="validToDate">
          <input type="text" class="form-control input-sm" name="onHireDate" id="onHireDate" ng-model="searchObject.onHireDate" placeholder='dd/mm/yyyy' nextvalue="offHireDate"/>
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
      <div class="col-md-1">     
        <button class="btn btn-primary" type="button" ng-click="excelexport()" tooltip="Excel Export" style="float: right; margin-right: 18px;">
         <i class="fa fa-download"></i>Excel Export 
        </button>
         <div class="excel"></div>
      </div>
     </div>
    </div>
		<div class="panel-body padding-0">
			<div class="table-responsive ">
				<table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<th class="width_1"><label class="i-checks m-b-none">
									<input type="checkbox" name="post[]"> <i></i>
							</label></th>
							<th class="sorting width_15" st-sort="chartererCode">Charter
								Hire Code</th>
							<th class="sorting width_15" st-sort="vesselName">Vessel
								Name</th>

							<th class="width_5">Action</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							data-ng-repeat="objCharterHireMaster in displayedCollection">
							<td class=""><label class="i-checks m-b-none"> <input
									type="checkbox" name="post[]"> <i></i>
							</label></td>
							<td><a data-ng-click="view(objCharterHireMaster.chartererCode)">
									<span tooltip="{{objCharterHireMaster.chartererCode}}"
									class="tool-tip-span font-blue">{{objCharterHireMaster.chartererCode}}</span>
							</a></td>
							<td>{{objCharterHireMaster.vesselName}}</td>
							<td class="td-actions text-center"><security:authorize
									access="hasRole('${form_code}_${modify}')">
									<span> <i class="fa  fa-pencil text-success text"
										data-ng-click="editCharterHireRow(objCharterHireMaster.chartererCode,objCharterHireMaster.eStatus)"></i>
									</span>
								</security:authorize> <security:authorize access="hasRole('${form_code}_${delete}')">
									<span> <i class="fa fa-trash-o text-danger-dker text"
										data-ng-click="deleteRow(objCharterHireMaster.chartererCode,$index,objCharterHireMaster.eStatus)"></i>
									</span>
								</security:authorize></td>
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


 
 