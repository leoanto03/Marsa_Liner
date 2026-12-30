
<style>
@import url('https://fonts.googleapis.com/css2?family=Poppins&display=swap');
* {
    margin: 0;
    padding: 0;
    box-sizing: border-box;
    font-family: 'Poppins', sans-serif;

}
html, body {
    width: 100%;
    height: 100%;
}
.main {
    width: 100%;
    height: 100%;
    display: flex;
    justify-content: center;
    align-items: center;
}
.card {
    text-align: center;
    box-shadow: 0px 0px 3px 3px #dddddd;
    height: auto;
    width: 350px;
    padding: 10px 15px;
    border-radius: 10px;
    margin-top: 7px;
    margin-bottom: 7px;
}
.card .title {
    font-size: 2em;
    margin: 15px;
}
.card .form {
    display: flex;
    align-items: center;
    justify-content: center;

}
.form label {
    cursor: pointer;
}
.card .form .input-radio {
    box-shadow: 0px 0px 0px 1px #6d6d6d;
    font-size: 3em;
    width: 25px;
    height: 25px;
    margin-right: 7px;

    border: 4px solid #fff;
    background-clip: border-box;
    border-radius: 50%;
    appearance: none;
    transition: background-color 0.3s, box-shadow 0.3s;

}
.card .form label {
    display: flex;
    margin: 10px 15px;
}

.input-radio.on:checked {
	box-shadow: 0px 0px 0px 4px #e5ff0d;
    background-color: #e3db13;
}
.input-radio.off:checked {
	box-shadow: 0px 0px 0px 4px #00eb27;
    background-color: #51ff6e;
}
</style>
<html>
  <body>
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<security:authentication var="user" property="principal" />
  <a id="BRExport" stype="display:none"
						href="filePath/BunkerSurveyorConfirmation.xls"
						download="BunkerSurveyorConfirmation.xls"></a>
			<div class="main">
				<div class="card">
					<div class="form">
						<label><input type="radio" class="input-radio off" ng_model="requestType" value="reqPO"
							name="pilih" checked>Req from PO</label> 
						<label><input type="radio" class="input-radio on" ng_model="requestType" value="reqMN"
							name="pilih">Manual Req</label>
					</div>
				</div>
			</div>
<div class="wrapper-md">
<div class="panel panel-default panel-default-form">
		 <div role="tabpanel"   ng-show="requestType=='reqPO'" >
			<div class="panel panel-default panel-default-list" st-table="displayedCollection1" st-safe-src="rowCollectionBunkerRate">
	   <%@include file="/views/layout/panel-header.jsp"%>
				<div class="panel-body padding-0">
				   <div class="table-responsive ">
				    <table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<th class="sorting width_8" st-sort="tenderContract">Survey Code</th>
							<th class="sorting width_10" st-sort="endDate">Bunker Confirmation</th>								
							<th class="sorting width_18" st-sort="tenderContract">Vessel</th>
							<th class="sorting width_8" st-sort="customer">Voyage</th>
							<th class="sorting width_8" st-sort="customer">Port</th>
							<th class="sorting width_8" st-sort="startDate">Date</th>
							<th class="sorting width_14" st-sort="endDate">Surveyor</th>
							<th class="sorting width_12" st-sort="endDate">Surveyor Type</th>
							<th class="sorting width_6" st-sort="endDate">Surveyor Fee</th>
							<th class="sorting width_8" st-sort="currencyCode">Surveyor Currency</th>
							<th class="sorting width_12">Files</th>
							<th class="sorting width_10" st-sort="remarks">Purchase Order Status</th>
							<th class="width_6">Action</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="objPortMasterItem in displayedCollection1">
							<!--  <td><a ng-click="viewReq(objPortMasterItem.bunkerCode,$index)"> <span
									tooltip="{{objPortMasterItem.porefNo}}"
									class="tool-tip-span font-blue">{{objPortMasterItem.porefNo}}</span>
							</a></td> --> 
							<td>{{objPortMasterItem.porefNo}}</td>
		                    <td>{{objPortMasterItem.bunkerconfNumber}}</td>
							<td>{{objPortMasterItem.vessel}}</td>
							<td>{{objPortMasterItem.voyage}}</td>
							<td>{{objPortMasterItem.port}}</td>
							<td>{{objPortMasterItem.surveyorDate}}</td>
							<td>{{objPortMasterItem.surveyor}}</td>
	                        <td>{{objPortMasterItem.type}}</td>
	                        <td>{{objPortMasterItem.surveyFee}}</td>
	                        <td>{{objPortMasterItem.currencyCode}}</td>
		                    <td>
		                    	<div class="" ng-repeat="(tIndex, filelist) in objPortMasterItem.files">
								<a id="tbnewExport{{tIndex}}" style="display: none"
											href="{{filelist.filepath}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>
											<div ng-if="filelist.bunkerCode!=''">
											{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex,filelist.filepath,filelist.filename)" style="color:green">{{filelist.filename}}</a>
											</div>
								</div>
							</td>
		                    <td>{{objPortMasterItem.remarks}}</td>
							<td class="width_10 td-actions text-center"  >
									<span ng-if="objPortMasterItem.verify=='delete'" > <i class="fa  fa-pencil text-success text"
										data-ng-click="EditReqRow(objPortMasterItem.bunkerCode,$index)"></i>
									</span> 
									<span ng-if="objPortMasterItem.verify=='delete' && !objPortMasterItem.surveyorPOExist" class="edit-button  padding-right-5"
											data-ng-click="sendMail(objPortMasterItem)" data-tooltip="Send Mail to Surveyor">
												<i class="icon-envelope red"></i>
									</span>
									<span ng-if="objPortMasterItem.verify=='delete' && !objPortMasterItem.surveyorPOExist" > <i class="fa fa-trash-o text-danger-dker text"
										data-ng-click="deleteRow(objPortMasterItem.bunkerCode,$index)"></i>
									</span>
									<span ng-if="objPortMasterItem.verify=='delete' && objPortMasterItem.surveyorPOExist" > <i class="fa fa-trash-o text-danger-dker text"
										data-ng-click="deleteReqRow(objPortMasterItem.bunkerCode,$index)"></i>
									</span>
								</td>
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
			 <div role="tabpanel"   ng-show="requestType=='reqMN'" >
			<div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
	   <%@include file="/views/layout/panel-header.jsp"%>
				<div class="panel-body padding-0">
				   <div class="table-responsive ">
				    <table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<th class="sorting width_8" st-sort="tenderContract">Code</th>
							<th class="sorting width_14" st-sort="endDate">Invoice No</th>
							<th class="sorting width_18" st-sort="tenderContract">Vessel</th>
							<th class="sorting width_8" st-sort="customer">Voyage</th>
							<th class="sorting width_8" st-sort="customer">Port</th>
							<th class="sorting width_8" st-sort="startDate">Date</th>
							<th class="sorting width_14" st-sort="endDate">Surveyor</th>
							<th class="sorting width_12" st-sort="endDate">Surveyor Type</th>
							<th class="sorting width_6" st-sort="endDate">Surveyor Fee</th>
							<th class="sorting width_8" st-sort="currencyCode">Surveyor Currency</th>
							<th class="sorting width_10" st-sort="endDate">Bunker Confirmation</th>
							<th class="sorting width_12">Files</th>
							<th class="sorting width_10" st-sort="remarks">Purchase Order Status</th>
							<th class="width_6">Action</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="objPortMasterItem in displayedCollection">
							<td><a ng-click="view(objPortMasterItem.bunkerCode,$index)"> <span
									tooltip="{{objPortMasterItem.porefNo}}"
									class="tool-tip-span font-blue">{{objPortMasterItem.porefNo}}</span>
<!-- 									  <td>{{objPortMasterItem.porefNo}}</td> -->
							</a></td> 
							<td>{{objPortMasterItem.inv}}</td>
							<td>{{objPortMasterItem.vessel}}</td>
							<td>{{objPortMasterItem.voyage}}</td>
							<td>{{objPortMasterItem.port}}</td>
							<td>{{objPortMasterItem.surveyorDate}}</td>
							<td>{{objPortMasterItem.surveyor}}</td>
	                        <td>{{objPortMasterItem.type}}</td>
	                        <td>{{objPortMasterItem.surveyFee}}</td>
	                        <td>{{objPortMasterItem.currencyCode}}</td>
		                    <td>{{objPortMasterItem.bunkerconfNumber}}</td>
		                    <td>
		                    	<div class="" ng-repeat="(tIndex, filelist) in objPortMasterItem.files">
								<a id="tbnewExport{{tIndex}}" style="display: none"
											href="{{filelist.filepath}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>
											<div ng-if="filelist.bunkerCode!=''">
											{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex,filelist.filepath,filelist.filename)" style="color:green">{{filelist.filename}}</a>
											</div>
								</div>
							</td>
		                    <td>{{objPortMasterItem.remarks}}</td>
							<td class="width_10 td-actions text-center"  >
									<span ng-if="objPortMasterItem.verify=='delete'" > <i class="fa  fa-pencil text-success text"
										data-ng-click="EditRow(objPortMasterItem.bunkerCode,$index)"></i>
									</span>
								
									<span ng-if="objPortMasterItem.verify=='delete'" > <i class="fa fa-trash-o text-danger-dker text"
										data-ng-click="deleteRow(objPortMasterItem.bunkerCode,$index)"></i>
									</span>
								</td>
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
		
		</div>
	</div>
  </body>

</html>