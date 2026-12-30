
<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
		<%@include file="/views/layout/panel-header.jsp"%>
		<div class="panel-body float-left padding-10" style="width: 100%;">
			 <div class="table-responsive" style="border: 1px solid #CCC;">
				<table class="table table-striped table-bordered table-hover dataTable no-footer">
					<thead>
						<tr>
							<th class="sorting width_15" st-sort="agreementRefNo">Agent Agreement No</th>
							<th class="sorting width_20" st-sort="agreementParty">Agent</th>
							<th class="sorting width_15" st-sort="currency">Agreement Date</th>
							<th class="sorting width_25" st-sort="factory">Registered Office</th>
							<th class="text-center width_10">Action</th>	
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
    <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="item in displayedCollection">
        <td class="font-blue" style="cursor:pointer" ng-click="view(item.agentAgreementId)">{{item.agentNumber}}</td>
        <td>{{item.agent}}</td>
        <td>{{item.disDate}}</td>
        <td>{{item.regOffice}}</td>
        <td class="td-actions text-center"> 
            <i class="fa fa-eye text-info" style="cursor:pointer" title="View" data-ng-click="view(item.agentAgreementId)"></i>
            <i class="fa fa-pencil text-success" style="cursor:pointer; margin-left:10px" title="Edit" data-ng-click="editRow(item.agentAgreementId)"></i>
            <i class="fa fa-trash-o text-danger-dker" style="cursor:pointer; margin-left:10px" title="Delete" data-ng-click="deleteRow(item.agentAgreementId)"></i>
            <i class="fa fa-file-word-o text-primary" style="cursor:pointer; margin-left:10px" title="Download Word" data-ng-click="agencyAgreementDraftPDF(item.agentNumber)"></i>
            <label class="text-success" style="cursor:pointer; margin-left:10px; margin-bottom:0" title="Upload Signed Copy">
                <i class="fa fa-upload"></i>
                <input type="file" style="display:none" onchange="var scope = angular.element(this).scope(); scope.uploadSigned(this, scope.item.agentAgreementId)" />
            </label>
            <i class="fa fa-folder-open text-warning" style="cursor:pointer; margin-left:10px" title="View Signed Copies" data-ng-click="viewSigned(item.agentAgreementId)"></i>
        </td>
    </tr>
</tbody>
				</table>
			</div> 
			<div style="display:none">
				<a id="agencyAgreementdraftPDF" href="filePath/agencyAgreementdraftPDF/agencyAgreementdraftPDF.docx" download="agencyAgreementNVO.docx"></a>
            </div>
			<footer class="panel-footer panel-footer-list">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
		</div>
	</div>
</div>

<!-- Signed copies / addendums popup (consolidated view) -->
<script type="text/ng-template" id="agencySignedDialog">
	<div class="ngdialog-content" style="padding:18px;">
		<h4 style="margin-top:0;">Signed Copies &amp; Addendums</h4>
		<table class="table table-bordered table-striped">
			<thead><tr><th>File</th><th>Uploaded By</th><th>Uploaded</th><th>Notes</th><th class="text-center" style="width:40px;"></th></tr></thead>
			<tbody>
				<tr ng-repeat="d in signedDocs">
					<td><a ng-click="openSignedFile(d.filePath)" style="cursor:pointer" class="text-info"><i class="fa fa-paperclip"></i> {{d.fileName}}</a></td>
					<td>{{d.uploadedBy}}</td>
					<td>{{d.uploadedDate}}</td>
					<td>{{d.notes}}</td>
					<td class="text-center"><i class="fa fa-trash-o text-danger" style="cursor:pointer" ng-click="deleteSignedDoc(d.addendumId)"></i></td>
				</tr>
				<tr ng-if="!signedDocs.length"><td colspan="5" class="text-center text-muted">No signed copies uploaded yet.</td></tr>
			</tbody>
		</table>
		<div class="text-right"><button class="btn btn-sm btn-default" ng-click="closeThisDialog()">Close</button></div>
	</div>
</script>
