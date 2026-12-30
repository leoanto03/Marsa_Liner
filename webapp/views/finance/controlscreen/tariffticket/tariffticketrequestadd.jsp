<style type="text/css">
	.tab {
		display: flex;
		border-bottom: 1px solid #ddd;
		/* Adds a line below the tabs */
	}

	.tab button {
		padding: 10px 20px;
		margin-right: 5px;
		background-color: #f7f7f7;
		border: 1px solid #ddd;
		border-radius: 4px;
		color: #4e4e4e;
		cursor: pointer;
		transition: background-color 0.3s ease, color 0.3s ease, border-color 0.3s ease;
	}

	.tab button:hover {
		background-color: #5bc0de;
		color: white;
		border-color: #46b8da;
	}

	.tab button.active {
		background-color: #428bca;
		color: white;
		border-color: #357ebd;
	}

	/* Optional: Ensure the active tab is visually distinguished */
	.tab button.active:hover {
		background-color: #357ebd;
		/* Darker shade for active tab on hover */
	}
</style>
<div class="wrapper-md">

	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp" %>
			<!-- TABS SHOW ONLY FOR ADMIN -->
			<div class="panel-body" ng-if="userId == 'M001'">
				<div class="tab">
					<button class="tablinks active" ng-click="switchTab('addRequestTab')">Tariff Request</button>
					<button class="tablinks" ng-click="switchTab('amendRequestTab')">Update Details</button>
				</div>

				<div id="addRequestTab" class="tabcontent">
					<%@include file="tariffAddRequestTab.jsp" %>
				</div>

				<div id="amendRequestTab" class="tabcontent" style="display: none;">
					<%@include file="tariffAmendRequestTab.jsp" %>
				</div>

			</div>
			<!-- TABS SHOW ONLY FOR ADMIN -->
			<div class="panel-body" ng-if="userId != 'M001'">
				<div id="addRequestTab" class="tabcontent">
					<%@include file="tariffAddRequestTab.jsp" %>
				</div>
			</div>
	</div>


</div>