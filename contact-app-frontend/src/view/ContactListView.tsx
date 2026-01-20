import ContactView from './ContactView.tsx';
import { useQuery } from '@tanstack/react-query';
import { type Contact, getContacts } from '../api/contacts';
import { useState } from 'react';

function ContactListView({ onEdit }: { onEdit: (contact: Contact) => void }) {
	const [openMenuId, setOpenMenuId] = useState<number | null>(null);

	const toggleMenuFor = (id: number) => {
		setOpenMenuId((prev) => (prev === id ? null : id));
	};

	const closeMenu = () => setOpenMenuId(null);

	const useGetContacts = useQuery({
		queryKey: ['contacts'],
		queryFn: getContacts,
	});

	return (
		<div
			onClick={closeMenu}
			className={'scrollbar scrollbar-thumb-neutral-800 scrollbar-track-neutral-900 flex flex-col gap-6'}
		>
			{useGetContacts.data?.contacts.map((contact) => (
				<ContactView
					key={contact.id}
					contact={contact}
					onEdit={() => onEdit(contact)}
					menuOpen={openMenuId === contact.id}
					onToggleMenu={() => toggleMenuFor(contact.id)}
					onCloseMenu={closeMenu}
				/>
			))}
		</div>
	);
}

export default ContactListView;
