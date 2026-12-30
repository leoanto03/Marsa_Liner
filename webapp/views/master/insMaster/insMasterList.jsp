<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
    <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
        
        <!-- Standard Header -->
        <%@include file="/views/layout/panel-header.jsp"%>
        <input type="hidden" value="${form_code}" id="form_code_id">

        <div class="panel-body float-left padding-10" style="width: 100%;">
            
            <!-- ADD BUTTON SECTION (Manual bypass for DB permission issue) -->
            <div class="row m-b-sm">
                <div class="col-sm-12 text-right">
                    <button class="btn btn-success" type="button" ng-click="add()">
                        <i class="fa fa-plus"></i> Add New Insurance
                    </button>
                </div>
            </div>

            <div class="table-responsive" style="border: 1px solid #CCC;">
                <table class="table table-striped table-bordered table-hover dataTable no-footer">
                    <thead style="background-color: #e2e2e2;">
                        <tr>
                            <th class="sorting width_15" st-sort="insDocId">Insurance ID</th>
                            <th class="sorting width_15" st-sort="company">Company</th>
                            <th class="sorting width_15" st-sort="policyNumber">Policy Number</th>
                            <th class="sorting width_10" st-sort="policyStartDate">Start Date</th>
                            <th class="sorting width_10" st-sort="policyExpiryDate">Expiry Date</th>
                            <th class="sorting width_10" st-sort="policyStatus">Status</th>
                            <th class="sorting width_10 text-center">Action</th>
                        </tr>
                    </thead>

                    <tbody class="dataTables-Main-Body">
                        <tr ng-repeat="item in displayedCollection" ng-class="$index % 2 == 0 ? 'even' : 'odd'">
                            <!-- ID Link to View -->
                            <td class="font-blue" ng-click="viewcall(item.insDocId)" style="cursor:pointer">{{item.insDocId}}</td>
                            <td>{{item.company}}</td>
                            <td>{{item.policyNumber}}</td>
                            <td>{{item.policyStartDate | date:'dd-MM-yyyy'}}</td>
                            <td>{{item.policyExpiryDate | date:'dd-MM-yyyy'}}</td>
                            <td>
                                <span class="label label-success" ng-if="item.policyStatus=='ACTIVE'">Active</span>
                                <span class="label label-warning" ng-if="item.policyStatus=='EXPIRED'">Expired</span>
                                <span class="label label-default" ng-if="item.policyStatus=='INACTIVE'">Inactive</span>
                            </td>
                            <td class="td-actions text-center">
                                <i class="fa fa-pencil text-success" title="Edit" ng-click="editRow(item.insDocId)" style="cursor:pointer;"></i>
                                <i class="fa fa-eye text-info" title="View" ng-click="viewcall(item.insDocId)" style="cursor:pointer; margin-left:10px;"></i>
                                <i class="fa fa-trash-o text-danger-dker" title="Delete" ng-click="deleteRow(item.insDocId)" style="cursor:pointer; margin-left:10px;"></i>
                            </td>
                        </tr>
                        <tr ng-if="rowCollection.length == 0">
                            <td colspan="7" class="text-center">No Records Found</td>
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