<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>

<div class="wrapper-md" ng-controller="boundWiseSetupListCtrl">
    <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="List">
        <%@include file="/views/layout/panel-header.jsp"%>
        <div class="panel-body float-left padding-0">

           
            <div class="table-responsive">
                <table class="table table-striped b-t b-light table-hover dataTable no-footer">
                    <thead class="dataTables-Main-Head">
                        <tr>
                        	<th class="sorting width_5" st-sort="sector">Sector</th>
                            <th class="sorting width_5" st-sort="pol">Pol</th>
                            <th class="sorting width_5" st-sort="poldir">Pol Dir</th>
                            <th class="sorting width_5" st-sort="pod">Pod</th>
                            <th class="sorting width_5" st-sort="poddir">Pod Dir</th>
                            
                            
                        </tr>
                    </thead>
                    <tbody class="dataTables-Main-Body">
                        
                        <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="Item in displayedCollection" >
     
                                
                                <td class="sorting width_5">{{ Item.sector }}</td>
								<td class="sorting width_5">{{ Item.pol }}</td>
								<td class="sorting width_5">{{ Item.poldir }}</td>
								<td class="sorting width_5">{{ Item.pod }}</td>
								<td class="sorting width_5">{{ Item.poddir }}</td>
								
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

