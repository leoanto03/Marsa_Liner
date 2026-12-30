<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>

<div class="wrapper-md" ng-controller="agentDirectoryCtrl">
    <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="agentList">
        <%@include file="/views/layout/panel-header.jsp"%>
        <div class="panel-body float-left padding-0">
<!--             <div class="form-group">
                 
                <button type="button" class="btn btn-primary" ng-click="">Upload</button> 
            </div> -->

            <!-- Table for Agent Directory -->
            <div class="table-responsive">
                <table class="table table-striped b-t b-light table-hover dataTable no-footer">
                    <thead class="dataTables-Main-Head">
                        <tr>
                        	<!-- <th class="sorting width_5" st-sort="agentCode">Agent Code</th> -->
                            <th class="sorting width_5" st-sort="pol">POL</th>
                            <th class="sorting width_15" st-sort="companyName">Company Name</th>
                            <th class="sorting width_5" st-sort="name">Name</th>
                            <th class="sorting width_5" st-sort="designation">Designation</th>
                            <th class="sorting width_5" st-sort="contactNumber">Contact Number</th>
                            <th class="sorting width_5" st-sort="emailId">Email ID</th>
                            <th class="sorting width_5" st-sort="remarks">Remarks</th>
                            <th class="text-center width_5">Action</th>
                        </tr>
                    </thead>
                    <tbody class="dataTables-Main-Body">
                        
                        <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="agentItem in displayedCollection" >
     
                                <!-- <td class="sorting width_5">{{ agentItem.agentCode }}</td> -->
                                <td class="sorting width_5">{{ agentItem.pol }}</td>
								<td class="sorting width_15">{{ agentItem.companyName }}</td>
								<td class="sorting width_5">{{ agentItem.name }}</td>
								<td class="sorting width_5">{{ agentItem.designation }}</td>
								<td class="sorting width_5">{{ agentItem.contactNumber }}</td>
								<td class="sorting width_5">{{ agentItem.emailId }}</td>
								<td class="sorting width_5">{{ agentItem.remarks }}</td>

                                <td class="td-actions text-center">
    <span>
        <i class="fa fa-pencil text-success text" data-ng-click="editRow(agentItem,$index)"></i>
    </span>
</td>
                            </tr>

                    </tbody>
                </table>
                <a id="tbbulkExportNew" stype="display:none" href="filePath/AGENTS_MATRIX.xlsx" download="AGENTS_MATRIX.xlsx"></a>
            </div>
            <footer class="panel-footer panel-footer-list">
                <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
            </footer>
        </div>
    </div>
</div>


<script type="text/ng-template" id="fileModal">
    <div class="modal-header">File Upload</div>
    <div class="row">
        <div class="col-lg-12">
            <div class="col-lg-12">
                <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadFile(this)" accept=".xls,.xlsx,.xlsm" />
            </div>
        </div>
    </div>
    <div class="modal-footer">
		<a ng-click="downloadFileNew()">Download sample file <b style="color: red;font-size: 13px;">New!</b></a>
        <button class="btn btn-info" type="button" ng-click="uploadAgentFile('U')">Upload</button>
        <button class="btn btn-info" type="button" ng-click="uploadAgentFile('O')">Overwrite</button>
        <button class="btn btn-danger" ng-click="closeFileDialog()">Cancel</button>
    </div>
</script>

<script type="text/javascript">
    $(document).ready(function() {
        $('[data-toggle="popover"]').popover();
    });
</script>
